package com.movieblast;

import a6.a2;
import a6.b3;
import a6.n0;
import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.h;
import androidx.multidex.MultiDexApplication;
import com.applovin.sdk.AppLovinSdk;
import com.appodeal.ads.Appodeal;
import com.appodeal.ads.initializing.ApdInitializationCallback;
import com.appodeal.ads.initializing.ApdInitializationError;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.gms.ads.MobileAds;
import com.ironsource.L6;
import com.movieblast.di.AppInjector;
import com.movieblast.ui.downloadmanager.core.model.data.entity.InfoAndPieces;
import com.movieblast.util.NativeUtils;
import com.stringcare.library.SC;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayConfiguration;
import com.unity3d.mediation.LevelPlayInitError;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;
import com.vungle.warren.InitCallback;
import com.vungle.warren.Vungle;
import com.vungle.warren.error.VungleException;
import com.wortise.res.WortiseSdk;
import dagger.android.DispatchingAndroidInjector;
import gm.j;
import gm.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import vt.a;
import wl.p;

/* loaded from: classes6.dex */
public class EasyPlexApp extends MultiDexApplication implements pi.a {

    /* renamed from: g, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f57356g;

    /* renamed from: b, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f57357b;

    /* renamed from: c, reason: collision with root package name */
    public h7.e f57358c;

    /* renamed from: d, reason: collision with root package name */
    public String f57359d;
    public i1.b f;

    public class a implements InitCallback {
        public final void onAutoCacheAdAvailable(String str) {
        }

        public final void onError(VungleException vungleException) {
        }

        public final void onSuccess() {
        }
    }

    public class b implements IUnityAdsInitializationListener {
        @Override // com.unity3d.ads.IUnityAdsInitializationListener
        public final void onInitializationComplete() {
            vt.a.a(L6.H1).a("Unity Ads initialized", new Object[0]);
        }

        @Override // com.unity3d.ads.IUnityAdsInitializationListener
        public final void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
            vt.a.a(L6.H1).c("Unity Ads init failed: %s", str);
        }
    }

    public class c implements LevelPlayInitListener {
        @Override // com.unity3d.mediation.LevelPlayInitListener
        public final void onInitFailed(@NonNull LevelPlayInitError levelPlayInitError) {
            Log.e("LevelPlayAds", levelPlayInitError.toString());
        }

        @Override // com.unity3d.mediation.LevelPlayInitListener
        public final void onInitSuccess(LevelPlayConfiguration levelPlayConfiguration) {
            levelPlayConfiguration.toString();
        }
    }

    public class d implements ApdInitializationCallback {
        @Override // com.appodeal.ads.initializing.ApdInitializationCallback
        public final void onInitializationFinished(@Nullable List<ApdInitializationError> list) {
        }
    }

    public class e implements ApdInitializationCallback {
        @Override // com.appodeal.ads.initializing.ApdInitializationCallback
        public final void onInitializationFinished(@Nullable List<ApdInitializationError> list) {
        }
    }

    public static String b() {
        String str = null;
        try {
            for (Signature signature : f57356g.getPackageManager().getPackageInfo("com.movieblast", 64).signatures) {
                str = signature.toCharsString();
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
        }
        return str;
    }

    @Override // pi.a
    public final dagger.android.a<Object> a() {
        AppInjector.a(this);
        return this.f57357b;
    }

    @Override // android.app.Application
    public final void onCreate() {
        Function0<? extends Context> function0 = SC.f59374a;
        Intrinsics.checkNotNullParameter(this, "c");
        SC.f59374a = new tg.d(this, 0);
        ArrayList arrayList = SC.f59375b;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((tg.a) it.next()).a();
            }
        }
        super.onCreate();
        AppInjector.a(this);
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("remote_config", 0);
        y5.a.f81040a = sharedPreferences;
        if (!sharedPreferences.contains("main_api2")) {
            y5.a.f81040a.edit().putString("main_api2", "").putBoolean("cache_clear", false).putString("track_panel", "").commit();
        }
        String str = y5.c.f81041a;
        Request.Builder builder = new Request.Builder();
        builder.j(y5.c.f81041a);
        y5.d.f81042a.a(new Request(builder)).enqueue(new y5.b());
        if (this.f57358c.b().N0() != null && !m4.b.b(this.f57358c)) {
            i1.b.e = n0.h(this.f57358c, this.f);
        }
        i1.b bVar = this.f;
        String str2 = t8.c.k;
        bVar.getClass();
        i1.b.f66269d = str2;
        NativeUtils.init(this);
        if (this.f57358c.b().f0() == 1) {
            f4.b.f64861a = getApplicationContext();
        }
        a.C2016a c2016a = vt.a.f80298a;
        c2016a.e("Creating MovieBlast Application", new Object[0]);
        c2016a.e(this.f57359d, new Object[0]);
        f57356g = getApplicationContext();
        if (g6.b.f65281g == null) {
            synchronized (g6.b.class) {
                try {
                    if (g6.b.f65281g == null) {
                        g6.b.f65281g = new g6.b(this);
                    }
                } finally {
                }
            }
        }
        g6.b bVar2 = g6.b.f65281g;
        bVar2.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            ArrayList arrayList2 = new ArrayList();
            androidx.browser.trusted.e.w();
            Context context = bVar2.f65282a;
            arrayList2.add(h.b(context.getText(R.string.Default)));
            androidx.browser.trusted.e.w();
            NotificationChannel d10 = androidx.core.graphics.c.d(context.getString(R.string.foreground_notification));
            d10.setShowBadge(false);
            arrayList2.add(d10);
            androidx.browser.trusted.e.w();
            arrayList2.add(androidx.core.graphics.d.d(context.getText(R.string.download_running)));
            androidx.browser.trusted.e.w();
            arrayList2.add(androidx.core.graphics.e.d(context.getText(R.string.pending)));
            androidx.browser.trusted.e.w();
            arrayList2.add(androidx.core.graphics.a.c(context.getText(R.string.finished)));
            bVar2.f65283b.createNotificationChannels(arrayList2);
        }
        wl.d<List<InfoAndPieces>> q2 = bVar2.f65285d.f68448b.c().q();
        p pVar = ln.a.f69653c;
        j b10 = q2.e(pVar).b(pVar);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        p pVar2 = ln.a.f69652b;
        cm.b.d(timeUnit, "unit is null");
        cm.b.d(pVar2, "scheduler is null");
        l lVar = new l(b10, timeUnit, pVar2);
        mm.c cVar = new mm.c(new a2(bVar2, 8), new b3(25));
        lVar.c(cVar);
        bVar2.f.c(cVar);
        if (this.f57358c.b().e() == 1 || this.f57358c.b().a() == 1 || this.f57358c.b().q() == 1) {
            MobileAds.initialize(f57356g, new m4.a());
        }
        if (this.f57358c.b().l() != null) {
            AudienceNetworkAds.initialize(f57356g);
        }
        if (this.f57358c.b().a2() != null) {
            Vungle.init(this.f57358c.b().a2(), f57356g, new a());
        }
        if (this.f57358c.b().O1() != null) {
            UnityAds.initialize(f57356g, this.f57358c.b().O1(), false, new b());
        }
        if (this.f57358c.b().R0() != null) {
            LevelPlay.init(f57356g, new LevelPlayInitRequest.Builder(this.f57358c.b().R0()).build(), new c());
        }
        if (this.f57358c.b().i() != null) {
            Appodeal.initialize(f57356g, this.f57358c.b().i(), 128, new d());
            Appodeal.initialize(f57356g, this.f57358c.b().i(), 3, new e());
        }
        if (this.f57358c.b().G() == 1 || this.f57358c.b().B() == 1 || this.f57358c.b().F() != null || this.f57358c.b().H() == 1) {
            AppLovinSdk.getInstance(f57356g).setMediationProvider("max");
            AppLovinSdk.initializeSdk(f57356g, new com.google.android.material.carousel.b(9));
        }
        if (this.f57358c.b().k2() != null) {
            WortiseSdk.initialize(this, this.f57358c.b().k2());
        }
        v8.d dVar = v8.d.f79984a;
        Intrinsics.checkNotNullParameter(this, "context");
        Intrinsics.checkNotNullParameter("4bccd2d1-5dc2-4d0b-afda-9192dc18ee19", "appId");
        v8.d.f79984a.getClass();
        ((v8.a) v8.d.f79985b.getValue()).d(this);
    }
}
