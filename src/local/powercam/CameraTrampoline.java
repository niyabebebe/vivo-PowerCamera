package local.powercam;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Intent;
import android.os.Bundle;

public class CameraTrampoline extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setShowWhenLocked(true);
        setTurnScreenOn(true);
        KeyguardManager km = (KeyguardManager) getSystemService(KEYGUARD_SERVICE);
        boolean locked = km != null && km.isKeyguardLocked();
        String action = locked ? "android.media.action.STILL_IMAGE_CAMERA_SECURE"
                               : "android.media.action.STILL_IMAGE_CAMERA";
        Intent i = new Intent(action);
        i.setPackage("com.android.camera");
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            startActivity(i);
        } catch (Exception e) {
            try {
                Intent l = getPackageManager().getLaunchIntentForPackage("com.android.camera");
                if (l != null) startActivity(l);
            } catch (Exception ignored) { }
        }
        finish();
        overridePendingTransition(0, 0);
    }
}
