package q5;

import com.ironsource.C4359z5;
import com.mbridge.msdk.foundation.download.Command;
import com.movieblast.EasyPlexApp;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Request.Builder b10 = chain.request().b();
        b10.a("Accept", C4359z5.M);
        b10.a("packagename", "com.movieblast");
        b10.d(Command.HTTP_HEADER_USER_AGENT, t8.c.f78943d);
        b10.a(InAppPurchaseMetaData.KEY_SIGNATURE, EasyPlexApp.b());
        b10.a("hash256", t8.a.a(EasyPlexApp.f57356g));
        return chain.proceed(new Request(b10));
    }
}
