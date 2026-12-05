package com.example.temporarylockscreen;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {
            Intent intent = new Intent(
                MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA
            );

            // 请求系统相机使用前置摄像头
            intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            intent.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);

            startActivity(intent);
            finish();

        } catch (Exception e) {
            Toast.makeText(
                this,
                "无法打开系统相机",
                Toast.LENGTH_SHORT
            ).show();

            finish();
        }
    }
}
