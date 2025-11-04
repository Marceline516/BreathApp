package com.example.mp_alternative;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.opencv.android.OpenCVLoader;
import org.opencv.core.Mat;
import org.opencv.core.MatOfRect;
import org.opencv.core.Rect;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class OpenCVFragment extends Fragment {

    private static final int REQUEST_IMAGE_PICK = 1;

    private ImageView imageView;
    private Button btnUpload;
    private CascadeClassifier faceDetector;
    private Bitmap lungOverlay;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_opencv, container, false);
        imageView = view.findViewById(R.id.imageView);
        btnUpload = view.findViewById(R.id.btnUpload);

        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "me.jpg");
        Intent scanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
        scanIntent.setData(Uri.fromFile(file));
        requireContext().sendBroadcast(scanIntent);

        lungOverlay = BitmapFactory.decodeResource(getResources(), R.drawable.lung);

        if (OpenCVLoader.initDebug()) {
            loadCascade();
        }

        btnUpload.setOnClickListener(v -> {
            Intent pickIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(pickIntent, REQUEST_IMAGE_PICK);
        });

        return view;
    }

    private void loadCascade() {
        try {
            InputStream is = getResources().openRawResource(R.raw.haarcascade_frontalface_default);
            File cascadeDir = getActivity().getDir("cascade", Activity.MODE_PRIVATE);
            File cascadeFile = new File(cascadeDir, "haarcascade_frontalface_default.xml");
            FileOutputStream os = new FileOutputStream(cascadeFile);

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = is.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            is.close();
            os.close();

            faceDetector = new CascadeClassifier(cascadeFile.getAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE_PICK && resultCode == Activity.RESULT_OK && data != null) {
            try {
                Uri imageUri = data.getData();
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(requireActivity().getContentResolver(), imageUri);
                detectAndOverlay(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void detectAndOverlay(Bitmap bitmap) {
        Bitmap mutableBitmap = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Mat mat = new Mat();
        org.opencv.android.Utils.bitmapToMat(mutableBitmap, mat);
        Imgproc.cvtColor(mat, mat, Imgproc.COLOR_RGBA2GRAY);

        MatOfRect faces = new MatOfRect();
        faceDetector.detectMultiScale(mat, faces, 1.1, 2, 2, new Size(100, 100), new Size());

        Canvas canvas = new Canvas(mutableBitmap);

        Rect largestFace = null;
        for (Rect face : faces.toArray()) {
            if (largestFace == null || face.width > largestFace.width) {
                largestFace = face;
            }
        }
        if (largestFace != null) {
            int x = largestFace.x;
            int y = largestFace.y + largestFace.height + 20;

            Bitmap scaledLung = Bitmap.createScaledBitmap(lungOverlay, largestFace.width, largestFace.height, false);
            canvas.drawBitmap(scaledLung, x, y, null);
        }

        imageView.setImageBitmap(mutableBitmap);
    }


}
