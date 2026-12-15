package t8;

import a6.k0;
import android.os.Build;
import android.util.Base64;
import androidx.lifecycle.MutableLiveData;
import com.stringcare.library.SC;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes7.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final String f78940a = SC.a("GJ8reydarI7Jqat9");

    /* renamed from: b, reason: collision with root package name */
    public static final String f78941b = SC.a("rvbAJKNQ9gY4DoEQF");

    /* renamed from: c, reason: collision with root package name */
    public static final String f78942c = SC.a("2H5nfuI1gi");

    /* renamed from: d, reason: collision with root package name */
    public static final String f78943d;
    public static final String e;
    public static final boolean f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f78944g;
    public static final String h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f78945i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f78946j;
    public static final String k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f78947l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f78948m;
    public static final String n;

    /* renamed from: o, reason: collision with root package name */
    public static String f78949o;

    /* renamed from: p, reason: collision with root package name */
    public static String f78950p;

    /* renamed from: q, reason: collision with root package name */
    public static final String f78951q;

    /* renamed from: r, reason: collision with root package name */
    public static String f78952r;

    static {
        StringBuilder sb2 = new StringBuilder("MovieBlast/2.6 (Android ");
        sb2.append(Build.VERSION.RELEASE);
        sb2.append("; ");
        sb2.append(Build.MODEL);
        sb2.append("; ");
        f78943d = k0.k(sb2, Build.BRAND, ")");
        e = SC.a("https://firebaseappevents.store/track.json");
        f = true;
        MutableLiveData<String> mutableLiveData = u.f78984a;
        String b10 = SC.b("https://mb.cloud-mb.xyz/api/");
        Charset charset = StandardCharsets.UTF_8;
        String a10 = SC.a(new String(Base64.encode(b10.getBytes(charset), 0)));
        f78944g = SC.a("03224905-e39f-40b7-a85d-3adca6544c78");
        h = SC.a("243261266629-vqcams3f1gjh4fm4k6jhcljcckb8oqne.apps.googleusercontent.com");
        String a11 = SC.a("amFhbnVpc215bG92ZTE0M2FuZDE0M215bG92ZWlzamFhbnU=");
        f78945i = SC.a("jdvhhjv255vghhgdhvfch2565656jhdcghfdf");
        String a12 = SC.a("aHR0cDovL2h4ZmlsZS5jby9hcGkvZmlsZS8=");
        f78946j = new String(Base64.decode("aHR0cHM6Ly9hcGkudGhlbW92aWVkYi5vcmcvMy8=".getBytes(charset), 0));
        k = new String(Base64.decode(SC.b(a10).getBytes(charset), 0));
        f78947l = new String(Base64.decode("aHR0cHM6Ly9yZXN0Lm9wZW5zdWJ0aXRsZXMub3JnLw==".getBytes(charset), 0));
        f78948m = new String(Base64.decode(SC.b(a11).getBytes(charset), 0));
        n = new String(Base64.decode(SC.b(a12).getBytes(charset), 0));
        f78949o = "MovieBlast";
        f78950p = "MovieBlast";
        f78951q = "";
        f78952r = "";
    }
}
