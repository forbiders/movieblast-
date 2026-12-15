package x5;

import android.os.Build;
import androidx.credentials.playservices.HiddenActivity$$ExternalSyntheticOutline0;
import androidx.lifecycle.MutableLiveData;
import com.stringcare.library.SC;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import t8.u;

/* loaded from: classes3.dex */
public final class d {
    public static String a(String str) {
        String encodeToString;
        Base64.Encoder encoder;
        try {
            String path = new URL(str).getPath();
            String valueOf = String.valueOf(System.currentTimeMillis() / 1000);
            String b10 = b();
            Charset charset = StandardCharsets.UTF_8;
            SecretKeySpec secretKeySpec = new SecretKeySpec(b10.getBytes(charset), "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKeySpec);
            byte[] doFinal = mac.doFinal((path + valueOf).getBytes(charset));
            if (Build.VERSION.SDK_INT >= 26) {
                encoder = Base64.getEncoder();
                encodeToString = encoder.encodeToString(doFinal);
            } else {
                encodeToString = android.util.Base64.encodeToString(doFinal, 2);
            }
            try {
                encodeToString = URLEncoder.encode(encodeToString, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
            return str + "?verify=" + valueOf + "-" + encodeToString;
        } catch (MalformedURLException e) {
            e = e;
            throw new RuntimeException(HiddenActivity$$ExternalSyntheticOutline0.m(e, new StringBuilder("Error generating HMAC: ")), e);
        } catch (InvalidKeyException e2) {
            e = e2;
            throw new RuntimeException(HiddenActivity$$ExternalSyntheticOutline0.m(e, new StringBuilder("Error generating HMAC: ")), e);
        } catch (NoSuchAlgorithmException e10) {
            e = e10;
            throw new RuntimeException(HiddenActivity$$ExternalSyntheticOutline0.m(e, new StringBuilder("Error generating HMAC: ")), e);
        }
    }

    public static String b() {
        MutableLiveData<String> mutableLiveData = u.f78984a;
        return SC.b(t8.c.f78940a) + SC.b(t8.c.f78941b) + SC.b(t8.c.f78942c);
    }
}
