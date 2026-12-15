package q5;

import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ironsource.C4359z5;
import com.mbridge.msdk.foundation.download.Command;
import com.movieblast.EasyPlexApp;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.logging.HttpLoggingInterceptor;
import st.a0;
import t8.u;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final OkHttpClient f73612a;

    /* renamed from: b, reason: collision with root package name */
    public static final OkHttpClient f73613b;

    /* renamed from: c, reason: collision with root package name */
    public static final a0 f73614c;

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f73615d;
    public static final a0 e;
    public static final a0 f;

    public static class a implements Interceptor {
        @Override // okhttp3.Interceptor
        @NonNull
        public final Response intercept(Interceptor.Chain chain) throws IOException {
            Request request = chain.request();
            if (u.c(EasyPlexApp.f57356g)) {
                vt.a.f80298a.e("Offline cache not applied", new Object[0]);
            } else {
                vt.a.f80298a.e("Offline cache applied", new Object[0]);
                Request.Builder b10 = request.b();
                b10.h("Pragma");
                b10.d("Cache-Control", "public, only-if-cached, max-stale=2419200");
                request = new Request(b10);
            }
            return chain.proceed(request);
        }
    }

    public static class b implements Interceptor {
        @Override // okhttp3.Interceptor
        @NonNull
        public final Response intercept(Interceptor.Chain chain) throws IOException {
            Response proceed = chain.proceed(chain.request());
            proceed.getClass();
            Intrinsics.checkNotNullParameter("Cache-Control", "name");
            String n = proceed.n("Cache-Control", null);
            if (n != null && !n.contains("no-store") && !n.contains("no-cache") && !n.contains("must-revalidate") && !n.contains("max-age=0")) {
                vt.a.f80298a.e("Response cache not applied", new Object[0]);
                return proceed;
            }
            vt.a.f80298a.e("Response cache applied", new Object[0]);
            Response.Builder q2 = proceed.q();
            Intrinsics.checkNotNullParameter("Pragma", "name");
            Headers.Builder builder = q2.f;
            builder.getClass();
            Intrinsics.checkNotNullParameter("Pragma", "name");
            _HeadersCommonKt.commonRemoveAll(builder, "Pragma");
            Intrinsics.checkNotNullParameter("Cache-Control", "name");
            Intrinsics.checkNotNullParameter("public, max-age=60", "value");
            Headers.Builder builder2 = q2.f;
            builder2.getClass();
            Intrinsics.checkNotNullParameter("Cache-Control", "name");
            Intrinsics.checkNotNullParameter("public, max-age=60", "value");
            _HeadersCommonKt.commonSet(builder2, "Cache-Control", "public, max-age=60");
            return q2.a();
        }
    }

    static {
        String str;
        new h7.e();
        new h7.b();
        new h7.g();
        Cache cache = new Cache(new File(EasyPlexApp.f57356g.getCacheDir(), "responses"), 31457280L);
        Gson create = new GsonBuilder().setLenient().create();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.b(new b());
        builder.a(new a());
        TimeUnit timeUnit = TimeUnit.MINUTES;
        builder.c(5L, timeUnit);
        builder.f(5L, timeUnit);
        builder.g(5L, timeUnit);
        builder.f = true;
        builder.f71510j = true;
        builder.f71509i = true;
        builder.f71511l = cache;
        builder.d(x5.c.a());
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        HttpLoggingInterceptor.Level level = HttpLoggingInterceptor.Level.f71647b;
        Intrinsics.checkNotNullParameter(level, "level");
        httpLoggingInterceptor.f71646d = level;
        builder.a(httpLoggingInterceptor);
        f73612a = new OkHttpClient(builder);
        OkHttpClient.Builder builder2 = new OkHttpClient.Builder();
        HttpLoggingInterceptor httpLoggingInterceptor2 = new HttpLoggingInterceptor();
        Intrinsics.checkNotNullParameter(level, "level");
        httpLoggingInterceptor2.f71646d = level;
        builder2.a(httpLoggingInterceptor2);
        builder2.d(x5.c.a());
        f73613b = new OkHttpClient(builder2);
        a0.b bVar = new a0.b();
        if (t8.c.f) {
            str = y5.a.f81040a.getString("main_api2", "");
            if (str.isEmpty()) {
                str = t8.c.k;
            }
        } else {
            str = t8.c.k;
        }
        bVar.c(str);
        bVar.a(new si.g());
        if (create == null) {
            throw new NullPointerException("gson == null");
        }
        bVar.b(new tt.a(create));
        f73614c = bVar.d();
        a0.b bVar2 = new a0.b();
        bVar2.c(t8.c.f78946j);
        bVar2.a(new si.g());
        bVar2.b(tt.a.c());
        f73615d = bVar2.d();
        a0.b bVar3 = new a0.b();
        bVar3.c(t8.c.n);
        bVar3.a(new si.g());
        bVar3.b(tt.a.c());
        bVar3.d();
        a0.b bVar4 = new a0.b();
        bVar4.c(t8.c.f78947l);
        bVar4.a(new si.g());
        bVar4.b(tt.a.c());
        e = bVar4.d();
        a0.b bVar5 = new a0.b();
        bVar5.c(t8.c.k);
        bVar5.a(new si.g());
        bVar5.b(tt.a.c());
        f = bVar5.d();
    }

    public static Object a() {
        OkHttpClient.Builder b10 = f73612a.b();
        b10.c(30L, TimeUnit.SECONDS);
        b10.b(new c());
        OkHttpClient okHttpClient = new OkHttpClient(b10);
        a0 a0Var = f73614c;
        a0Var.getClass();
        a0.b bVar = new a0.b(a0Var);
        bVar.f78604b = okHttpClient;
        return bVar.d().b(q5.a.class);
    }

    public static Object b(final h7.g gVar) {
        OkHttpClient.Builder b10 = f73613b.b();
        b10.a(new Interceptor() { // from class: q5.f
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Request.Builder b11 = chain.request().b();
                h7.g gVar2 = h7.g.this;
                gVar2.b();
                if (gVar2.b().a() != null) {
                    b11.a("Authorization", "Bearer " + gVar2.b().a());
                    b11.a("token", t8.c.f78948m);
                    b11.a("Accept", C4359z5.M);
                    b11.d(Command.HTTP_HEADER_USER_AGENT, t8.c.f78943d);
                }
                return chain.proceed(new Request(b11));
            }
        });
        OkHttpClient okHttpClient = new OkHttpClient(b10);
        a0 a0Var = f73614c;
        a0Var.getClass();
        a0.b bVar = new a0.b(a0Var);
        bVar.f78604b = okHttpClient;
        return bVar.d().b(q5.a.class);
    }
}
