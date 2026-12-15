package com.movieblast.ui.seriedetails;

import a6.i0;
import a6.l0;
import a6.m0;
import a6.n0;
import a6.o1;
import ai.j;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.i;
import android.view.KeyEvent;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.webkit.ProxyConfig;
import c7.h4;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.hy;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.appodeal.ads.Appodeal;
import com.facebook.ads.InterstitialAd;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.SessionManagerListener;
import com.movieblast.R;
import com.movieblast.data.local.entity.History;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.local.entity.Series;
import com.movieblast.data.model.media.Resume;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.streaming.l;
import com.movieblast.ui.viewmodels.LoginViewModel;
import com.movieblast.ui.viewmodels.SerieDetailViewModel;
import com.movieblast.util.NativeUtils;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Vungle;
import fi.n;
import h7.c;
import h7.d;
import h7.g;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import l8.a1;
import l8.b1;
import l8.c1;
import l8.d1;
import l8.e1;
import l8.f1;
import l8.k;
import l8.p1;
import l8.w0;
import l8.z0;
import org.jetbrains.annotations.NotNull;
import r5.m;
import s5.l7;
import t8.o;
import t8.u;

/* loaded from: classes7.dex */
public class SerieDetailsActivity extends AppCompatActivity {
    public static final /* synthetic */ int O = 0;
    public k A;
    public boolean B;
    public boolean C;
    public Media D;
    public Series E;
    public CastContext F;
    public CastSession H;
    public e I;
    public String J;
    public e6.b K;
    public j M;
    public w0 N;

    /* renamed from: b, reason: collision with root package name */
    public MaxRewardedAd f58271b;

    /* renamed from: c, reason: collision with root package name */
    public MaxInterstitialAd f58272c;
    public LoginViewModel f;

    /* renamed from: g, reason: collision with root package name */
    public String f58274g;
    public l7 h;

    /* renamed from: i, reason: collision with root package name */
    public h4 f58275i;

    /* renamed from: j, reason: collision with root package name */
    public t8.b f58276j;
    public d k;

    /* renamed from: l, reason: collision with root package name */
    public q8.a f58277l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f58278m;
    public m n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f58279o;

    /* renamed from: p, reason: collision with root package name */
    public h7.e f58280p;

    /* renamed from: q, reason: collision with root package name */
    public g f58281q;

    /* renamed from: r, reason: collision with root package name */
    public ViewModelProvider.Factory f58282r;

    /* renamed from: s, reason: collision with root package name */
    public RewardedAd f58283s;

    /* renamed from: t, reason: collision with root package name */
    public SharedPreferences f58284t;

    /* renamed from: u, reason: collision with root package name */
    public c f58285u;

    /* renamed from: v, reason: collision with root package name */
    public r5.k f58286v;

    /* renamed from: w, reason: collision with root package name */
    public String f58287w;

    /* renamed from: x, reason: collision with root package name */
    public String f58288x;

    /* renamed from: y, reason: collision with root package name */
    public SerieDetailViewModel f58289y;

    /* renamed from: z, reason: collision with root package name */
    public j7.b f58290z;

    /* renamed from: d, reason: collision with root package name */
    public boolean f58273d = false;
    public final a G = new a();
    public final Handler L = new Handler(Looper.getMainLooper());

    public class a implements SessionManagerListener<CastSession> {
        public a() {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final void onSessionEnded(@NonNull CastSession castSession, int i2) {
            CastSession castSession2 = castSession;
            SerieDetailsActivity serieDetailsActivity = SerieDetailsActivity.this;
            if (castSession2 == serieDetailsActivity.H) {
                serieDetailsActivity.H = null;
            }
            serieDetailsActivity.invalidateOptionsMenu();
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionEnding(@NotNull CastSession castSession) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionResumeFailed(@NotNull CastSession castSession, int i2) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final void onSessionResumed(@NonNull CastSession castSession, boolean z2) {
            SerieDetailsActivity serieDetailsActivity = SerieDetailsActivity.this;
            serieDetailsActivity.H = castSession;
            serieDetailsActivity.invalidateOptionsMenu();
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionResuming(@NotNull CastSession castSession, @NotNull String str) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionStartFailed(@NotNull CastSession castSession, int i2) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final void onSessionStarted(@NonNull CastSession castSession, @NonNull String str) {
            SerieDetailsActivity serieDetailsActivity = SerieDetailsActivity.this;
            serieDetailsActivity.H = castSession;
            serieDetailsActivity.invalidateOptionsMenu();
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionStarting(@NonNull CastSession castSession) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionSuspended(@NotNull CastSession castSession, int i2) {
        }
    }

    public static void G(SerieDetailsActivity serieDetailsActivity, History history, c5.b bVar, Media media) {
        serieDetailsActivity.getClass();
        float parseFloat = Float.parseFloat(bVar.e().get(0).r());
        String p02 = history.p0();
        String str = history.f57426z0;
        Integer j10 = i0.j(bVar.e().get(0));
        String k = bVar.e().get(0).k();
        String valueOf = String.valueOf(bVar.e().get(0).i());
        String str2 = history.D0;
        String str3 = history.f57423w0;
        String valueOf2 = String.valueOf(bVar.e().get(0).i());
        String o3 = bVar.e().get(0).o();
        String D = bVar.e().get(0).q().get(0).D();
        int z2 = bVar.e().get(0).q().get(0).z();
        int q2 = bVar.e().get(0).q().get(0).q();
        String s10 = bVar.e().get(0).q().get(0).s();
        String r3 = bVar.e().get(0).q().get(0).r();
        String C = bVar.e().get(0).q().get(0).C();
        if (!C.startsWith(ProxyConfig.MATCH_HTTP)) {
            String concat = DtbConstants.HTTPS.concat(C);
            C = (serieDetailsActivity.f58280p.b().f1() == null || !i.s(serieDetailsActivity.f58280p, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
        }
        String str4 = C;
        if (serieDetailsActivity.f58280p.b().f1() != null && i.s(serieDetailsActivity.f58280p, "linkcheck")) {
            a7.i.p(str4);
        }
        Intent intent = new Intent(serieDetailsActivity, (Class<?>) EasyPlexMainPlayer.class);
        intent.putExtra("easyplex_media_key", k5.a.c(history.F0, null, D, "1", p02, str4, o3, null, j10, str2, valueOf2, str, k, str3, Integer.valueOf(history.B0), valueOf, Integer.valueOf(history.V()), z2, history.K(), media.U(), bVar.e().get(0).g().intValue(), bVar.e().get(0).n().intValue(), serieDetailsActivity.f58274g, media.getName(), parseFloat, s10, r3, q2));
        intent.putExtra("movie", media);
        serieDetailsActivity.startActivity(intent);
    }

    public static void H(SerieDetailsActivity serieDetailsActivity, String str, History history, c5.b bVar, Media media) {
        serieDetailsActivity.getClass();
        String p02 = history.p0();
        String str2 = history.f57426z0;
        Integer j10 = i0.j(bVar.e().get(0));
        String k = bVar.e().get(0).k();
        String valueOf = String.valueOf(bVar.e().get(0).p());
        String str3 = history.D0;
        String str4 = history.f57423w0;
        String valueOf2 = String.valueOf(bVar.e().get(0).p());
        String o3 = bVar.e().get(0).o();
        float parseFloat = Float.parseFloat(bVar.e().get(0).r());
        String D = bVar.e().get(0).q().get(0).D();
        int z2 = bVar.e().get(0).q().get(0).z();
        int q2 = bVar.e().get(0).q().get(0).q();
        String s10 = bVar.e().get(0).q().get(0).s();
        String r3 = bVar.e().get(0).q().get(0).r();
        Intent intent = new Intent(serieDetailsActivity, (Class<?>) EasyPlexMainPlayer.class);
        intent.putExtra("easyplex_media_key", k5.a.c(history.F0, null, D, "1", p02, str, o3, null, j10, str3, valueOf2, str2, k, str4, Integer.valueOf(history.B0), valueOf, Integer.valueOf(history.V()), z2, history.K(), media.U(), bVar.e().get(0).g().intValue(), bVar.e().get(0).n().intValue(), serieDetailsActivity.f58274g, media.getName(), parseFloat, s10, r3, q2));
        intent.putExtra("movie", media);
        serieDetailsActivity.startActivity(intent);
    }

    public static void I(SerieDetailsActivity serieDetailsActivity) {
        if (serieDetailsActivity.isFinishing()) {
            return;
        }
        t8.d.c(serieDetailsActivity, serieDetailsActivity.getString(R.string.adblockmsg));
    }

    public final void J() {
        this.f58289y.b(this.D.getId());
        this.f58289y.f58580d.observe(this, new l(this, 2));
        this.B = true;
        if (this.C) {
            j jVar = new j(this, 12);
            this.M = jVar;
            this.L.postDelayed(jVar, 300L);
        }
    }

    public final void K() {
        if (this.f58283s == null) {
            RewardedAd.load(this, this.f58280p.b().r(), new AdRequest.Builder().build(), new e1(this));
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void L(String str) throws ParseException {
        if (str == null || str.trim().isEmpty()) {
            this.h.C.setText("");
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy");
        if (this.f58284t.getString(this.f58287w, this.f58288x).equals(this.f58288x)) {
            finishAffinity();
        }
        this.h.C.setText(simpleDateFormat2.format(simpleDateFormat.parse(str)));
    }

    public final void M(History history, Resume resume) {
        if (resume == null) {
            this.h.N.setProgress(0);
            this.h.N.setVisibility(8);
            this.h.V.setVisibility(8);
            this.h.f75172w.setVisibility(8);
            return;
        }
        K();
        if (resume.w() == null || resume.s() == null || !resume.w().equals(history.G0) || !u.p(this).equals(resume.q())) {
            this.h.N.setProgress(0);
            this.h.N.setVisibility(8);
            this.h.V.setVisibility(8);
            this.h.f75172w.setVisibility(8);
            return;
        }
        this.h.f75172w.setVisibility(0);
        this.h.N.setVisibility(0);
        this.h.N.setProgress((int) ((resume.s().intValue() * 100.0d) / resume.r().intValue()));
        this.h.V.setText(u.l(n0.f(resume, resume.r().intValue()), true));
    }

    public final void N(History history, Media media) {
        m mVar = this.n;
        m0.f(mVar.f74036j.M(history.E0, this.f58280p.b().f70498a).f(jn.a.f68260b)).b(new p1(this, history, media));
    }

    public final void O(History history, Media media) {
        String a02 = this.f58280p.b().a0();
        if (getString(R.string.applovin).equals(a02)) {
            if (this.f58271b.isReady()) {
                this.f58271b.showAd();
            }
            this.f58271b.setListener(new c1(this, history, media));
            return;
        }
        if (getString(R.string.vungle).equals(a02)) {
            Vungle.loadAd(this.f58280p.b().f2(), new a1(0));
            Vungle.playAd(this.f58280p.b().f2(), new AdConfig(), new b1(this, history, media));
            return;
        }
        if (getString(R.string.ironsource).equals(a02)) {
            LevelPlayRewardedAd levelPlayRewardedAd = new LevelPlayRewardedAd(this.f58280p.b().X0());
            levelPlayRewardedAd.setListener(new z0(this, levelPlayRewardedAd, history, media));
            levelPlayRewardedAd.loadAd();
            if (this.f58280p.b().f1() == null || i.s(this.f58280p, "adblocker")) {
                Toast.makeText(this, "Loading ad, please wait...", 1).show();
                return;
            } else {
                x5.b.c(this);
                N(history, media);
                return;
            }
        }
        if (getString(R.string.unityads).equals(a02)) {
            UnityAds.load(this.f58280p.b().Q1(), new b(this, history, media));
            if (this.f58280p.b().f1() == null || i.s(this.f58280p, "adblocker")) {
                Toast.makeText(this, "Loading ad, please wait...", 1).show();
                return;
            } else {
                x5.b.c(this);
                N(history, media);
                return;
            }
        }
        if (getString(R.string.admob).equals(a02)) {
            RewardedAd rewardedAd = this.f58283s;
            if (rewardedAd == null) {
                u.a(getApplicationContext(), "The rewarded ad wasn't ready yet");
                return;
            } else {
                rewardedAd.setFullScreenContentCallback(new f1(this, 0));
                this.f58283s.show(this, new hy(this, history, media));
                return;
            }
        }
        if (getString(R.string.facebook).equals(a02)) {
            InterstitialAd interstitialAd = new InterstitialAd(this, this.f58280p.b().l());
            interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new d1(this, interstitialAd, history, media)).build());
        } else if (getString(R.string.appodeal).equals(a02)) {
            Appodeal.show(this, 128);
            Appodeal.setRewardedVideoCallbacks(new n(this, history, media));
            if (this.f58280p.b().f1() == null || i.s(this.f58280p, "adblocker")) {
                Toast.makeText(this, "Loading ad, please wait...", 1).show();
            } else {
                x5.b.c(this);
                N(history, media);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(@NonNull KeyEvent keyEvent) {
        if (this.F != null) {
            CastContext.g();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        com.kaopiz.kprogresshud.b.a(this);
        super.onCreate(bundle);
        l7 l7Var = (l7) DataBindingUtil.setContentView(this, R.layout.serie_details);
        this.h = l7Var;
        l7Var.getClass();
        this.h.a(this.f58277l);
        this.f58277l.f73676r.set(Boolean.valueOf(this.f58280p.b().B0() == 1));
        if (l0.f(this.f58285u) != 1 && !z5.a.a(this)) {
            if (this.f58280p.b().D() != null && !this.f58280p.b().D().isEmpty()) {
                MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(this.f58280p.b().D(), this);
                this.f58272c = maxInterstitialAd;
                maxInterstitialAd.loadAd();
            }
            String a02 = this.f58280p.b().a0();
            if (getString(R.string.applovin).equals(a02)) {
                MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(this.f58280p.b().F(), this);
                this.f58271b = maxRewardedAd;
                maxRewardedAd.loadAd();
            }
            if (getString(R.string.vungle).equals(a02) && this.f58280p.b().a2() != null) {
                Vungle.loadAd(this.f58280p.b().e2(), new o1(1));
            }
        }
        Intent intent = getIntent();
        this.D = (Media) (Build.VERSION.SDK_INT >= 33 ? intent.getParcelableExtra("movie", Media.class) : intent.getParcelableExtra("movie"));
        if (this.f58280p.b().Z1() == 1 && this.f58278m) {
            this.h.f75160i.performClick();
            u.a(getApplicationContext(), getString(R.string.vpn_message));
        }
        if (r7.a.a(this)) {
            try {
                this.F = CastContext.f(this);
                this.I = new e(this, 8);
            } catch (Exception e) {
                this.F = null;
                vt.a.a("Cast").d(e, "Cast module unavailable", new Object[0]);
            }
        }
        this.B = false;
        this.h.F.setVisibility(0);
        this.h.Q.setVisibility(8);
        this.f58289y = (SerieDetailViewModel) new ViewModelProvider(this, this.f58282r).get(SerieDetailViewModel.class);
        this.f = (LoginViewModel) new ViewModelProvider(this, this.f58282r).get(LoginViewModel.class);
        J();
        this.h.H.setHasFixedSize(true);
        this.h.H.setNestedScrollingEnabled(false);
        this.h.H.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.h.H.addItemDecoration(new o(1, u.h(this, 0)));
        this.h.H.setAdapter(this.f58290z);
        u.Q(this);
        if (this.f58280p.b().n0() != 1) {
            this.h.f75169t.setVisibility(8);
            this.h.f75162l.setVisibility(8);
        }
        if (x5.a.b(this) && this.f58280p.b().f1() != null && i.s(this.f58280p, "dnswarn")) {
            t8.d.c(this, getString(R.string.dns_warn_msg));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        l7 l7Var = this.h;
        if (l7Var != null && this.N != null && l7Var.Q.getViewTreeObserver().isAlive()) {
            this.h.Q.getViewTreeObserver().removeOnScrollChangedListener(this.N);
        }
        this.h.h.removeAllViews();
        this.h.h.removeAllViewsInLayout();
        if (this.f58283s != null) {
            this.f58283s = null;
        }
        LevelPlayBannerAdView levelPlayBannerAdView = u.k;
        if (levelPlayBannerAdView != null) {
            levelPlayBannerAdView.destroy();
            u.k = null;
        }
        Appodeal.destroy(4);
        com.bumptech.glide.c.b(this).a();
        j jVar = this.M;
        if (jVar != null) {
            this.L.removeCallbacks(jVar);
        }
        this.h = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        e eVar;
        CastContext castContext = this.F;
        if (castContext != null && (eVar = this.I) != null) {
            castContext.h(eVar);
            this.F.d().e(this.G, CastSession.class);
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        e eVar;
        u.w(this.f58280p.b().H0(), this);
        CastContext castContext = this.F;
        if (castContext != null && (eVar = this.I) != null) {
            castContext.a(eVar);
            this.F.d().a(this.G, CastSession.class);
            if (this.H == null) {
                this.H = CastContext.f(this).d().c();
            }
        }
        if (this.f58280p.b().Z1() == 1 && this.f58278m) {
            this.h.f75160i.performClick();
            u.a(getApplicationContext(), getString(R.string.vpn_message));
        }
        if (this.B && this.C) {
            this.A.notifyDataSetChanged();
        }
        super.onResume();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            u.o(this, true, 0);
        }
    }
}
