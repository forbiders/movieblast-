package com.movieblast.ui.seriedetails;

import a6.j0;
import a6.k0;
import a6.v0;
import a6.x;
import a6.z2;
import a7.k;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.i;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.view.t;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import b7.s0;
import c7.j2;
import c7.r1;
import c7.v1;
import com.amazon.device.ads.DtbConstants;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.appodeal.ads.Appodeal;
import com.facebook.ads.InterstitialAd;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.common.images.WebImage;
import com.ironsource.L6;
import com.movieblast.R;
import com.movieblast.data.local.entity.History;
import com.movieblast.data.model.episode.LatestEpisodes;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import com.unity3d.services.banners.UnityBanners;
import com.vungle.ads.BuildConfig;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Vungle;
import d3.v;
import f0.j;
import h7.e;
import h7.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import l8.m0;
import l8.n0;
import l8.o0;
import l8.p0;
import l8.q0;
import l8.r0;
import org.jetbrains.annotations.NotNull;
import r5.m;
import s5.s4;
import t8.h;
import t8.u;

/* loaded from: classes7.dex */
public class EpisodeDetailsActivity extends AppCompatActivity {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f58255r = 0;

    /* renamed from: b, reason: collision with root package name */
    public CountDownTimer f58256b;

    /* renamed from: d, reason: collision with root package name */
    public s4 f58258d;
    public RewardedAd f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f58259g;

    @Nullable
    public ApplicationInfo h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    public ApplicationInfo f58260i;

    /* renamed from: j, reason: collision with root package name */
    public e f58261j;
    public h7.c k;

    /* renamed from: l, reason: collision with root package name */
    public g f58262l;

    /* renamed from: m, reason: collision with root package name */
    public m f58263m;
    public History n;

    /* renamed from: o, reason: collision with root package name */
    public String f58264o;

    /* renamed from: p, reason: collision with root package name */
    public String f58265p;

    /* renamed from: c, reason: collision with root package name */
    public final sm.a f58257c = new sm.a();

    /* renamed from: q, reason: collision with root package name */
    public boolean f58266q = false;

    public class a extends RewardedAdLoadCallback {
        public a() {
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
            EpisodeDetailsActivity episodeDetailsActivity = EpisodeDetailsActivity.this;
            episodeDetailsActivity.f = null;
            episodeDetailsActivity.getClass();
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public final void onAdLoaded(@NonNull RewardedAd rewardedAd) {
            EpisodeDetailsActivity episodeDetailsActivity = EpisodeDetailsActivity.this;
            episodeDetailsActivity.getClass();
            episodeDetailsActivity.f = rewardedAd;
        }
    }

    public class b extends CountDownTimer {
        public b() {
            super(5000L, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            EpisodeDetailsActivity.this.f58258d.h.performClick();
        }

        @Override // android.os.CountDownTimer
        @SuppressLint({"SetTextI18n"})
        public final void onTick(long j10) {
            EpisodeDetailsActivity.this.f58258d.f75461q.setText("Up Next in : " + (j10 / 1000) + " s");
        }
    }

    public static void G(EpisodeDetailsActivity episodeDetailsActivity, LatestEpisodes latestEpisodes) {
        episodeDetailsActivity.f58258d.f75457l.setRating(latestEpisodes.W() / 2.0f);
        episodeDetailsActivity.f58258d.f75462r.setText(String.valueOf(latestEpisodes.W()));
        episodeDetailsActivity.f58258d.f75460p.setText("Seasons: " + latestEpisodes.N());
        episodeDetailsActivity.f58258d.f75458m.setText(latestEpisodes.C());
        t8.g e02 = ((t8.g) ((h) com.bumptech.glide.c.f(episodeDetailsActivity.getApplicationContext())).q().U(latestEpisodes.S())).W().e0(R.drawable.placehoder_episodes);
        j.a aVar = j.f64757a;
        e02.X(aVar).h0(m0.g.c()).N(episodeDetailsActivity.f58258d.f);
        ((t8.g) ((h) com.bumptech.glide.c.f(episodeDetailsActivity.getApplicationContext())).q().U(latestEpisodes.S())).W().e0(R.drawable.placehoder_episodes).X(aVar).N(episodeDetailsActivity.f58258d.f75455i);
        episodeDetailsActivity.f58258d.n.setText("S0" + latestEpisodes.N() + ExifInterface.LONGITUDE_EAST + latestEpisodes.B() + " : " + latestEpisodes.A());
        episodeDetailsActivity.f58258d.f75459o.setVisibility(8);
        episodeDetailsActivity.f58258d.k.setVisibility(8);
        episodeDetailsActivity.f58258d.f75454g.setVisibility(0);
        episodeDetailsActivity.f58258d.h.setOnClickListener(new androidx.navigation.ui.c(4, episodeDetailsActivity, latestEpisodes));
    }

    public final void H() {
        if (this.f == null) {
            RewardedAd.load(this, this.f58261j.b().r(), new AdRequest.Builder().build(), new a());
        }
    }

    public final void I(LatestEpisodes latestEpisodes) {
        this.f58265p = latestEpisodes.I();
        this.f58264o = latestEpisodes.D();
        if (latestEpisodes.x().equals("1")) {
            String J = latestEpisodes.J();
            Intent intent = new Intent(this, (Class<?>) EmbedActivity.class);
            intent.putExtra("link", J);
            startActivity(intent);
            return;
        }
        if (latestEpisodes.T() == 1) {
            i1.b bVar = new i1.b(this);
            if (this.f58261j.b().N0() != null && !m4.b.b(this.f58261j)) {
                i1.b.e = this.f58261j.b().N0();
            }
            i1.b.f66269d = t8.c.k;
            bVar.f66272b = new n0(this, latestEpisodes);
            bVar.b(latestEpisodes.J());
            return;
        }
        CastSession c2 = CastContext.f(this).d().c();
        if (c2 != null && c2.c()) {
            String J2 = latestEpisodes.J();
            if (!J2.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat = DtbConstants.HTTPS.concat(J2);
                J2 = (this.f58261j.b().f1() == null || !i.s(this.f58261j, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
            }
            if (this.f58261j.b().f1() != null && i.s(this.f58261j, "linkcheck")) {
                a7.i.p(J2);
            }
            CastSession c10 = CastContext.f(this).d().c();
            String str = "S0" + latestEpisodes.N() + ExifInterface.LONGITUDE_EAST + latestEpisodes.B() + " : " + latestEpisodes.A();
            MediaMetadata mediaMetadata = new MediaMetadata(1);
            mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", str);
            mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", latestEpisodes.getName());
            mediaMetadata.j1(new WebImage(0, 0, Uri.parse(latestEpisodes.K())));
            ArrayList arrayList = new ArrayList();
            MediaInfo.Builder builder = new MediaInfo.Builder(J2);
            builder.b(1);
            builder.f33661c = mediaMetadata;
            builder.e = arrayList;
            MediaInfo a10 = builder.a();
            RemoteMediaClient j10 = c10.j();
            if (j10 == null) {
                vt.a.a("TAG").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
                return;
            }
            s7.a b10 = s7.a.b(this);
            PopupMenu popupMenu = new PopupMenu(this, this.f58258d.f75453d);
            popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
            popupMenu.setOnMenuItemClickListener(new v1(this, a10, 2, j10));
            popupMenu.show();
            return;
        }
        if (this.f58261j.b().Y1() != 1) {
            String J3 = latestEpisodes.J();
            if (!J3.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat2 = DtbConstants.HTTPS.concat(J3);
                J3 = (this.f58261j.b().f1() == null || !i.s(this.f58261j, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
            }
            if (this.f58261j.b().f1() != null && i.s(this.f58261j, "linkcheck")) {
                a7.i.p(J3);
            }
            K(latestEpisodes, J3);
            return;
        }
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.dialog_bottom_stream);
        dialog.setCancelable(false);
        WindowManager.LayoutParams g2 = j0.g(dialog.getWindow(), 0);
        k0.o(dialog, g2);
        g2.gravity = 80;
        g2.width = -1;
        g2.height = -1;
        LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
        LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
        LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
        LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
        String J4 = latestEpisodes.J();
        if (!J4.startsWith(ProxyConfig.MATCH_HTTP)) {
            String concat3 = DtbConstants.HTTPS.concat(J4);
            J4 = (this.f58261j.b().f1() == null || !i.s(this.f58261j, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : x5.d.a(concat3);
        }
        String str2 = J4;
        if (this.f58261j.b().f1() != null && i.s(this.f58261j, "linkcheck")) {
            a7.i.p(str2);
        }
        linearLayout.setOnClickListener(new x((Object) this, str2, (Object) latestEpisodes, dialog, 4));
        linearLayout2.setOnClickListener(new z2((Object) this, str2, (Object) latestEpisodes, dialog, 5));
        int i2 = 4;
        linearLayout4.setOnClickListener(new s0(this, str2, latestEpisodes, dialog, i2));
        linearLayout3.setOnClickListener(new j2(this, latestEpisodes, str2, dialog, i2));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
        dialog.findViewById(R.id.bt_close).setOnClickListener(new v0(dialog, 8));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
    }

    public final void J(LatestEpisodes latestEpisodes) {
        String X = this.f58261j.b().X();
        if (BuildConfig.OMSDK_PARTNER_NAME.equals(X)) {
            Vungle.loadAd(this.f58261j.b().f2(), new p0());
            Vungle.playAd(this.f58261j.b().f2(), new AdConfig(), new q0(this, latestEpisodes));
            return;
        }
        if ("Ironsource".equals(X)) {
            if (this.f58261j.b().f1() != null && i.s(this.f58261j, "adblocker")) {
                L();
            }
            LevelPlayRewardedAd levelPlayRewardedAd = new LevelPlayRewardedAd(this.f58261j.b().X0());
            levelPlayRewardedAd.setListener(new o0(this, levelPlayRewardedAd, latestEpisodes));
            levelPlayRewardedAd.loadAd();
            if (this.f58261j.b().f1() == null || i.s(this.f58261j, "adblocker")) {
                Toast.makeText(this, "Loading ad, please wait...", 1).show();
                return;
            } else {
                x5.b.c(this);
                I(latestEpisodes);
                return;
            }
        }
        if (L6.H1.equals(X)) {
            UnityAds.load(this.f58261j.b().Q1(), new com.movieblast.ui.seriedetails.a(this, latestEpisodes));
            if (this.f58261j.b().f1() == null || i.s(this.f58261j, "adblocker")) {
                Toast.makeText(this, "Loading ad, please wait...", 1).show();
                return;
            } else {
                x5.b.c(this);
                I(latestEpisodes);
                return;
            }
        }
        if ("Admob".equals(X)) {
            RewardedAd rewardedAd = this.f;
            if (rewardedAd == null) {
                Toast.makeText(this, "The rewarded ad wasn't ready yet", 0).show();
                return;
            } else {
                rewardedAd.setFullScreenContentCallback(new l8.s0(this));
                this.f.show(this, new k(9, this, latestEpisodes));
                return;
            }
        }
        if ("Facebook".equals(X)) {
            InterstitialAd interstitialAd = new InterstitialAd(this, this.f58261j.b().l());
            interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new r0(this, interstitialAd, latestEpisodes)).build());
        } else if ("Appodeal".equals(X)) {
            Appodeal.show(this, 128);
            Appodeal.setRewardedVideoCallbacks(new v(this, latestEpisodes));
            if (this.f58261j.b().f1() == null || i.s(this.f58261j, "adblocker")) {
                Toast.makeText(this, "Loading ad, please wait...", 1).show();
            } else {
                x5.b.c(this);
                I(latestEpisodes);
            }
        }
    }

    public final void K(LatestEpisodes latestEpisodes, String str) {
        int intValue = latestEpisodes.U().equals("serie") ? latestEpisodes.M().intValue() : latestEpisodes.r().intValue();
        String valueOf = String.valueOf(latestEpisodes.B());
        String valueOf2 = latestEpisodes.U().equals("serie") ? String.valueOf(latestEpisodes.z()) : String.valueOf(latestEpisodes.q());
        String A = latestEpisodes.A();
        String S = latestEpisodes.S();
        String str2 = latestEpisodes.U().equals("serie") ? "1" : "anime";
        String Q = latestEpisodes.Q();
        String str3 = "S0" + latestEpisodes.N() + ExifInterface.LONGITUDE_EAST + latestEpisodes.B() + " : " + latestEpisodes.A();
        float W = latestEpisodes.W();
        Intent intent = new Intent(this, (Class<?>) EasyPlexMainPlayer.class);
        intent.putExtra("easyplex_media_key", k5.a.c(String.valueOf(latestEpisodes.H()), null, Q, str2, str3, str, S, null, Integer.valueOf(Integer.parseInt(valueOf)), String.valueOf(latestEpisodes.N()), valueOf2, String.valueOf(intValue), A, latestEpisodes.P(), 0, valueOf2, latestEpisodes.L(), latestEpisodes.G().intValue(), this.f58265p, latestEpisodes.K(), latestEpisodes.E().intValue(), latestEpisodes.R().intValue(), this.f58264o, latestEpisodes.getName(), W, latestEpisodes.w(), latestEpisodes.u(), latestEpisodes.s()));
        startActivity(intent);
        History history = new History(String.valueOf(latestEpisodes.H()), String.valueOf(latestEpisodes.H()), latestEpisodes.K(), str3, "", "");
        this.n = history;
        history.f57415o0 = latestEpisodes.getName();
        this.n.o1(latestEpisodes.K());
        this.n.A1(str3);
        this.n.F0(latestEpisodes.S());
        this.n.A0 = String.valueOf(latestEpisodes.B());
        this.n.f57426z0 = String.valueOf(intValue);
        History history2 = this.n;
        history2.f57424x0 = intValue;
        history2.B0 = 0;
        history2.f57420t0 = "1";
        history2.B1(String.valueOf(latestEpisodes.H()));
        History history3 = this.n;
        history3.E0 = valueOf2;
        history3.C0 = latestEpisodes.A();
        History history4 = this.n;
        history4.G0 = valueOf2;
        history4.F0 = String.valueOf(latestEpisodes.H());
        this.n.D0 = String.valueOf(latestEpisodes.N());
        this.n.f57423w0 = latestEpisodes.P();
        this.n.d1(this.f58265p);
        this.n.p1(latestEpisodes.L().intValue());
        this.n.K1(latestEpisodes.W());
        this.n.f57425y0 = this.f58264o;
        this.f58257c.b(new ym.a(new t(this, 20)).d(jn.a.f68260b).a());
    }

    public final void L() {
        if (isFinishing()) {
            return;
        }
        t8.d.c(this, getString(R.string.adblockmsg));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        com.kaopiz.kprogresshud.b.a(this);
        super.onCreate(bundle);
        this.f58258d = (s4) DataBindingUtil.setContentView(this, R.layout.layout_episode_notifcation);
        u.o(this, true, 0);
        u.Q(this);
        LatestEpisodes latestEpisodes = (LatestEpisodes) getIntent().getParcelableExtra("movie");
        if (!this.f58266q) {
            String a02 = this.f58261j.b().a0();
            if (getString(R.string.vungle).equals(a02)) {
                Vungle.loadAd(this.f58261j.b().f2(), new m0());
            } else if (getString(R.string.applovin).equals(a02)) {
                MaxRewardedAd.getInstance(this.f58261j.b().F(), this).loadAd();
            }
            this.f58266q = true;
            H();
        }
        this.f58258d.f75452c.setOnClickListener(new r1(this, 4));
        Handler handler = new Handler(Looper.getMainLooper());
        FrameLayout frameLayout = this.f58258d.f75451b;
        Objects.requireNonNull(frameLayout);
        handler.postDelayed(new androidx.activity.a(frameLayout, 22), 500L);
        this.f58258d.f75451b.setOnClickListener(new com.applovin.impl.mediation.debugger.ui.testmode.c(this, 8));
        if (latestEpisodes.U().equals("serie")) {
            m mVar = this.f58263m;
            mVar.f74036j.O0(String.valueOf(latestEpisodes.z()), mVar.f74038m.b().Q()).f(jn.a.f68260b).d(qm.b.a()).b(new c());
            return;
        }
        m mVar2 = this.f58263m;
        mVar2.f74036j.o(String.valueOf(latestEpisodes.q()), mVar2.f74038m.b().Q()).f(jn.a.f68260b).d(qm.b.a()).b(new d());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        CountDownTimer countDownTimer = this.f58256b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        UnityBanners.destroy();
        Appodeal.destroy(4);
        com.bumptech.glide.c.b(this).a();
        this.f58258d = null;
        super.onDestroy();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        if (new java.io.BufferedReader(new java.io.InputStreamReader(java.lang.Runtime.getRuntime().exec(new java.lang.String[]{"/system/xbin/which", "su"}).getInputStream())).readLine() != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        if (r0.contains("test-keys") != false) goto L28;
     */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r13 = this;
            h7.e r0 = r13.f58261j
            n5.b r0 = r0.b()
            int r0 = r0.Z1()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L1f
            boolean r0 = r13.f58259g
            if (r0 == 0) goto L1f
            r13.onBackPressed()
            r0 = 2131955709(0x7f130ffd, float:1.9547953E38)
            android.widget.Toast r0 = android.widget.Toast.makeText(r13, r0, r1)
            r0.show()
        L1f:
            android.content.pm.ApplicationInfo r0 = r13.f58260i
            if (r0 == 0) goto L30
            r0 = 2131955446(0x7f130ef6, float:1.954742E38)
            android.widget.Toast r0 = android.widget.Toast.makeText(r13, r0, r1)
            r0.show()
            r13.finishAffinity()
        L30:
            h7.e r0 = r13.f58261j
            n5.b r0 = r0.b()
            int r0 = r0.v1()
            if (r0 != r2) goto L40
            android.content.pm.ApplicationInfo r0 = r13.h
            if (r0 != 0) goto La0
        L40:
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = t8.u.f78984a
            java.lang.String r11 = "/data/local/su"
            java.lang.String r12 = "/su/bin/su"
            java.lang.String r3 = "/system/app/Superuser.apk"
            java.lang.String r4 = "/sbin/su"
            java.lang.String r5 = "/system/bin/su"
            java.lang.String r6 = "/system/xbin/su"
            java.lang.String r7 = "/data/local/xbin/su"
            java.lang.String r8 = "/data/local/bin/su"
            java.lang.String r9 = "/system/sd/xbin/su"
            java.lang.String r10 = "/system/bin/failsafe/su"
            java.lang.String[] r0 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            r3 = r1
        L5b:
            r4 = 10
            if (r3 >= r4) goto L6f
            r4 = r0[r3]
            java.io.File r5 = new java.io.File
            r5.<init>(r4)
            boolean r4 = r5.exists()
            if (r4 == 0) goto L6d
            goto La0
        L6d:
            int r3 = r3 + r2
            goto L5b
        L6f:
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L94
            java.lang.String r2 = "/system/xbin/which"
            java.lang.String r3 = "su"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}     // Catch: java.lang.Throwable -> L94
            java.lang.Process r0 = r0.exec(r2)     // Catch: java.lang.Throwable -> L94
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L94
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L94
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L94
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L94
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L94
            java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L94
            if (r0 == 0) goto L94
            goto La0
        L94:
            java.lang.String r0 = android.os.Build.TAGS
            if (r0 == 0) goto Lad
            java.lang.String r2 = "test-keys"
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto Lad
        La0:
            r0 = 2131955375(0x7f130eaf, float:1.9547276E38)
            android.widget.Toast r0 = android.widget.Toast.makeText(r13, r0, r1)
            r0.show()
            r13.finishAffinity()
        Lad:
            super.onResume()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.movieblast.ui.seriedetails.EpisodeDetailsActivity.onResume():void");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            u.o(this, true, 0);
        }
    }

    public class c implements rm.h<c5.b> {
        public c() {
        }

        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        public final void onError(@NotNull Throwable th2) {
        }

        @Override // rm.h
        public final void onNext(@NotNull c5.b bVar) {
            Iterator<LatestEpisodes> it = bVar.i().iterator();
            while (it.hasNext()) {
                EpisodeDetailsActivity.G(EpisodeDetailsActivity.this, it.next());
            }
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }

    public class d implements rm.h<c5.b> {
        public d() {
        }

        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        public final void onError(@NotNull Throwable th2) {
        }

        @Override // rm.h
        public final void onNext(@NotNull c5.b bVar) {
            Iterator<LatestEpisodes> it = bVar.i().iterator();
            while (it.hasNext()) {
                EpisodeDetailsActivity.G(EpisodeDetailsActivity.this, it.next());
            }
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }
}
