package d8;

import android.content.Context;
import com.google.android.exoplayer2.ext.okhttp.OkHttpDataSource;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.JavaNetCookieJar;
import okhttp3.OkHttpClient;
import t8.c;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int f63973a = (int) TimeUnit.SECONDS.toMillis(30);

    /* renamed from: b, reason: collision with root package name */
    public static final int f63974b = (int) TimeUnit.MINUTES.toMillis(5);

    /* renamed from: c, reason: collision with root package name */
    public static OkHttpClient f63975c;

    public static synchronized DefaultDataSource.Factory a(Context context) {
        DefaultDataSource.Factory factory;
        synchronized (a.class) {
            factory = new DefaultDataSource.Factory(context.getApplicationContext(), b());
        }
        return factory;
    }

    public static synchronized OkHttpDataSource.Factory b() {
        OkHttpDataSource.Factory factory;
        synchronized (a.class) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("Referer", c.f78949o);
                hashMap.put("x-request-x", "com.movieblast");
                CookieManager cookieManager = new CookieManager();
                cookieManager.setCookiePolicy(CookiePolicy.ACCEPT_ORIGINAL_SERVER);
                CookieHandler.setDefault(cookieManager);
                if (f63975c == null) {
                    OkHttpClient.Builder builder = new OkHttpClient.Builder();
                    long j10 = f63973a;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    builder.c(j10, timeUnit);
                    long j11 = f63974b;
                    builder.f(j11, timeUnit);
                    builder.g(j11, timeUnit);
                    builder.f = true;
                    builder.f71509i = true;
                    builder.f71510j = true;
                    JavaNetCookieJar cookieJar = new JavaNetCookieJar(cookieManager);
                    Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
                    builder.k = cookieJar;
                    builder.d(x5.c.a());
                    f63975c = new OkHttpClient(builder);
                }
                factory = new OkHttpDataSource.Factory(f63975c);
                factory.f29816c = c.f78943d;
                factory.a(hashMap);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return factory;
    }
}
