package com.movieblast.ui.moviedetails;

import a6.i0;
import a6.j0;
import a6.k0;
import a6.l0;
import a6.m0;
import a6.n0;
import a6.r1;
import a6.v0;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.i;
import android.util.Log;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.t;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.ProxyConfig;
import c7.h4;
import c7.j;
import c7.w1;
import com.amazon.device.ads.DtbConstants;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.appodeal.ads.Appodeal;
import com.facebook.ads.InterstitialAd;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.cast.TextTrackStyle;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.SessionManagerListener;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.common.images.WebImage;
import com.kaopiz.kprogresshud.d;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.movieblast.R;
import com.movieblast.data.local.entity.Download;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.genres.Genre;
import com.movieblast.data.model.media.Resume;
import com.movieblast.ui.moviedetails.MovieDetailsActivity;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.ui.viewmodels.LoginViewModel;
import com.movieblast.ui.viewmodels.MovieDetailViewModel;
import com.movieblast.util.NativeUtils;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener;
import com.vungle.warren.Vungle;
import i7.n;
import i7.q;
import i7.r;
import i7.s;
import i7.y;
import i7.z;
import j7.h;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import r5.k;
import r5.m;
import s5.i3;
import t8.o;
import t8.p;
import t8.u;

/* loaded from: classes4.dex */
public class MovieDetailsActivity extends AppCompatActivity {
    public static final /* synthetic */ int O = 0;
    public RewardedAd A;
    public Media B;
    public String C;
    public Download D;
    public CastContext E;
    public CastSession G;
    public t H;
    public MaxRewardedAd I;
    public com.wortise.res.rewarded.RewardedAd J;
    public a6.b L;
    public i7.g M;
    public com.kaopiz.kprogresshud.d N;

    /* renamed from: b, reason: collision with root package name */
    public MaxInterstitialAd f57881b;

    /* renamed from: d, reason: collision with root package name */
    public LoginViewModel f57883d;
    public CountDownTimer f;
    public i3 h;

    /* renamed from: i, reason: collision with root package name */
    public ViewModelProvider.Factory f57885i;

    /* renamed from: j, reason: collision with root package name */
    public MovieDetailViewModel f57886j;
    public SharedPreferences k;

    /* renamed from: l, reason: collision with root package name */
    public h7.e f57887l;

    /* renamed from: m, reason: collision with root package name */
    public j7.b f57888m;
    public k n;

    /* renamed from: o, reason: collision with root package name */
    public m f57889o;

    /* renamed from: p, reason: collision with root package name */
    public i1.b f57890p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f57891q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f57892r;

    /* renamed from: s, reason: collision with root package name */
    public h7.c f57893s;

    /* renamed from: t, reason: collision with root package name */
    public h7.d f57894t;

    /* renamed from: u, reason: collision with root package name */
    public String f57895u;

    /* renamed from: v, reason: collision with root package name */
    public String f57896v;

    /* renamed from: w, reason: collision with root package name */
    public h7.g f57897w;

    /* renamed from: x, reason: collision with root package name */
    public q8.a f57898x;

    /* renamed from: y, reason: collision with root package name */
    public h4 f57899y;

    /* renamed from: z, reason: collision with root package name */
    public e6.b f57900z;

    /* renamed from: c, reason: collision with root package name */
    public boolean f57882c = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f57884g = false;
    public final g F = new g();
    public final Handler K = new Handler(Looper.getMainLooper());

    public class a implements LevelPlayRewardedAdListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LevelPlayRewardedAd f57901a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f57902b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Media f57903c;

        public a(LevelPlayRewardedAd levelPlayRewardedAd, boolean z2, Media media) {
            this.f57901a = levelPlayRewardedAd;
            this.f57902b = z2;
            this.f57903c = media;
        }

        @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
        public final /* synthetic */ void onAdClicked(LevelPlayAdInfo levelPlayAdInfo) {
            nh.a.a(this, levelPlayAdInfo);
        }

        @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
        public final void onAdClosed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
        }

        @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
        public final void onAdDisplayFailed(@NonNull LevelPlayAdError levelPlayAdError, @NonNull LevelPlayAdInfo levelPlayAdInfo) {
            Log.e("LevelPlayAds", levelPlayAdError.toString());
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            if (movieDetailsActivity.f57887l.b().f1() == null || !i.s(movieDetailsActivity.f57887l, "adblocker")) {
                return;
            }
            com.kaopiz.kprogresshud.d dVar = movieDetailsActivity.N;
            if (dVar != null) {
                dVar.b();
            }
            MovieDetailsActivity.H(movieDetailsActivity);
        }

        @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
        public final void onAdDisplayed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
            com.kaopiz.kprogresshud.d dVar = MovieDetailsActivity.this.N;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
        public final /* synthetic */ void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
            nh.a.d(this, levelPlayAdInfo);
        }

        @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
        public final void onAdLoadFailed(@NonNull LevelPlayAdError levelPlayAdError) {
            Log.e("LevelPlayAds", levelPlayAdError.toString());
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            if (movieDetailsActivity.f57887l.b().f1() == null || !i.s(movieDetailsActivity.f57887l, "adblocker")) {
                return;
            }
            com.kaopiz.kprogresshud.d dVar = movieDetailsActivity.N;
            if (dVar != null) {
                dVar.b();
            }
            MovieDetailsActivity.H(movieDetailsActivity);
        }

        @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
        public final void onAdLoaded(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
            this.f57901a.showAd(MovieDetailsActivity.this);
        }

        @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
        public final void onAdRewarded(@NonNull LevelPlayReward levelPlayReward, @NonNull LevelPlayAdInfo levelPlayAdInfo) {
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            if (movieDetailsActivity.f57887l.b().f1() == null || !i.s(movieDetailsActivity.f57887l, "adblocker")) {
                return;
            }
            boolean z2 = this.f57902b;
            Media media = this.f57903c;
            if (!z2) {
                movieDetailsActivity.L(media);
            } else {
                x5.b.c(movieDetailsActivity);
                movieDetailsActivity.P(media);
            }
        }
    }

    public class b implements LevelPlayInterstitialAdListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LevelPlayInterstitialAd f57905a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f57906b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Media f57907c;

        public b(LevelPlayInterstitialAd levelPlayInterstitialAd, boolean z2, Media media) {
            this.f57905a = levelPlayInterstitialAd;
            this.f57906b = z2;
            this.f57907c = media;
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final /* synthetic */ void onAdClicked(LevelPlayAdInfo levelPlayAdInfo) {
            mh.a.a(this, levelPlayAdInfo);
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final void onAdClosed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            if (movieDetailsActivity.f57887l.b().f1() == null || !i.s(movieDetailsActivity.f57887l, "adblocker")) {
                return;
            }
            boolean z2 = this.f57906b;
            Media media = this.f57907c;
            if (!z2) {
                movieDetailsActivity.L(media);
            } else {
                x5.b.c(movieDetailsActivity);
                movieDetailsActivity.P(media);
            }
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final void onAdDisplayFailed(@NonNull LevelPlayAdError levelPlayAdError, @NonNull LevelPlayAdInfo levelPlayAdInfo) {
            Log.e("LevelPlayAds", levelPlayAdError.toString());
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            if (movieDetailsActivity.f57887l.b().f1() == null || !i.s(movieDetailsActivity.f57887l, "adblocker")) {
                return;
            }
            com.kaopiz.kprogresshud.d dVar = movieDetailsActivity.N;
            if (dVar != null) {
                dVar.b();
            }
            MovieDetailsActivity.H(movieDetailsActivity);
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final void onAdDisplayed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
            com.kaopiz.kprogresshud.d dVar = MovieDetailsActivity.this.N;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final /* synthetic */ void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
            mh.a.d(this, levelPlayAdInfo);
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final void onAdLoadFailed(@NonNull LevelPlayAdError levelPlayAdError) {
            Log.e("LevelPlayAds", levelPlayAdError.toString());
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            if (movieDetailsActivity.f57887l.b().f1() == null || !i.s(movieDetailsActivity.f57887l, "adblocker")) {
                return;
            }
            com.kaopiz.kprogresshud.d dVar = movieDetailsActivity.N;
            if (dVar != null) {
                dVar.b();
            }
            MovieDetailsActivity.H(movieDetailsActivity);
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final void onAdLoaded(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
            this.f57905a.showAd(MovieDetailsActivity.this);
        }
    }

    public class c implements IUnityAdsLoadListener {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f57909b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Media f57910c;

        public class a implements IUnityAdsShowListener {
            public a() {
            }

            @Override // com.unity3d.ads.IUnityAdsShowListener
            public final void onUnityAdsShowClick(String str) {
            }

            @Override // com.unity3d.ads.IUnityAdsShowListener
            public final void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
                c cVar = c.this;
                if (MovieDetailsActivity.this.f57887l.b().f1() == null || !i.s(MovieDetailsActivity.this.f57887l, "adblocker")) {
                    return;
                }
                if (!cVar.f57909b) {
                    MovieDetailsActivity.this.L(cVar.f57910c);
                } else {
                    x5.b.c(MovieDetailsActivity.this);
                    MovieDetailsActivity.this.P(cVar.f57910c);
                }
            }

            @Override // com.unity3d.ads.IUnityAdsShowListener
            public final void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
                j0.p("Ad show failed: ", str2, "ExoPlayerLib");
                c cVar = c.this;
                if (MovieDetailsActivity.this.f57887l.b().f1() == null || !i.s(MovieDetailsActivity.this.f57887l, "adblocker")) {
                    return;
                }
                com.kaopiz.kprogresshud.d dVar = MovieDetailsActivity.this.N;
                if (dVar != null) {
                    dVar.b();
                }
                MovieDetailsActivity.H(MovieDetailsActivity.this);
            }

            @Override // com.unity3d.ads.IUnityAdsShowListener
            public final void onUnityAdsShowStart(String str) {
                com.kaopiz.kprogresshud.d dVar = MovieDetailsActivity.this.N;
                if (dVar != null) {
                    dVar.b();
                }
            }
        }

        public c(boolean z2, Media media) {
            this.f57909b = z2;
            this.f57910c = media;
        }

        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public final void onUnityAdsAdLoaded(String str) {
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            UnityAds.show(movieDetailsActivity, movieDetailsActivity.f57887l.b().P1(), new a());
        }

        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
            j0.p("Ad load failed: ", str2, "ExoPlayerLib");
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            if (movieDetailsActivity.f57887l.b().f1() == null || !i.s(movieDetailsActivity.f57887l, "adblocker")) {
                return;
            }
            com.kaopiz.kprogresshud.d dVar = movieDetailsActivity.N;
            if (dVar != null) {
                dVar.b();
            }
            MovieDetailsActivity.H(movieDetailsActivity);
        }
    }

    public class d implements IUnityAdsLoadListener {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f57913b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Media f57914c;

        public class a implements IUnityAdsShowListener {
            public a() {
            }

            @Override // com.unity3d.ads.IUnityAdsShowListener
            public final void onUnityAdsShowClick(String str) {
            }

            @Override // com.unity3d.ads.IUnityAdsShowListener
            public final void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
                d dVar = d.this;
                if (MovieDetailsActivity.this.f57887l.b().f1() == null || !i.s(MovieDetailsActivity.this.f57887l, "adblocker")) {
                    return;
                }
                if (!dVar.f57913b) {
                    MovieDetailsActivity.this.L(dVar.f57914c);
                } else {
                    x5.b.c(MovieDetailsActivity.this);
                    MovieDetailsActivity.this.P(dVar.f57914c);
                }
            }

            @Override // com.unity3d.ads.IUnityAdsShowListener
            public final void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
                j0.p("Ad show failed: ", str2, "ExoPlayerLib");
                d dVar = d.this;
                if (MovieDetailsActivity.this.f57887l.b().f1() == null || !i.s(MovieDetailsActivity.this.f57887l, "adblocker")) {
                    return;
                }
                com.kaopiz.kprogresshud.d dVar2 = MovieDetailsActivity.this.N;
                if (dVar2 != null) {
                    dVar2.b();
                }
                MovieDetailsActivity.H(MovieDetailsActivity.this);
            }

            @Override // com.unity3d.ads.IUnityAdsShowListener
            public final void onUnityAdsShowStart(String str) {
                com.kaopiz.kprogresshud.d dVar = MovieDetailsActivity.this.N;
                if (dVar != null) {
                    dVar.b();
                }
            }
        }

        public d(boolean z2, Media media) {
            this.f57913b = z2;
            this.f57914c = media;
        }

        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public final void onUnityAdsAdLoaded(String str) {
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            UnityAds.show(movieDetailsActivity, movieDetailsActivity.f57887l.b().Q1(), new a());
        }

        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
            j0.p("Ad load failed: ", str2, "ExoPlayerLib");
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            if (movieDetailsActivity.f57887l.b().f1() == null || !i.s(movieDetailsActivity.f57887l, "adblocker")) {
                return;
            }
            com.kaopiz.kprogresshud.d dVar = movieDetailsActivity.N;
            if (dVar != null) {
                dVar.b();
            }
            MovieDetailsActivity.H(movieDetailsActivity);
        }
    }

    public class g implements SessionManagerListener<CastSession> {
        public g() {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final void onSessionEnded(@NotNull CastSession castSession, int i2) {
            CastSession castSession2 = castSession;
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            if (castSession2 == movieDetailsActivity.G) {
                movieDetailsActivity.G = null;
            }
            movieDetailsActivity.invalidateOptionsMenu();
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionEnding(@NotNull CastSession castSession) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionResumeFailed(@NotNull CastSession castSession, int i2) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final void onSessionResumed(@NotNull CastSession castSession, boolean z2) {
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            movieDetailsActivity.G = castSession;
            movieDetailsActivity.invalidateOptionsMenu();
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionResuming(@NotNull CastSession castSession, @NotNull String str) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final void onSessionStartFailed(@NotNull CastSession castSession, int i2) {
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            u.a(movieDetailsActivity.getApplicationContext(), movieDetailsActivity.getString(R.string.unable_cast));
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final void onSessionStarted(@NotNull CastSession castSession, @NotNull String str) {
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            movieDetailsActivity.G = castSession;
            movieDetailsActivity.invalidateOptionsMenu();
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionStarting(@NotNull CastSession castSession) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionSuspended(@NotNull CastSession castSession, int i2) {
        }
    }

    public static void G(MovieDetailsActivity movieDetailsActivity, Resume resume) {
        if (resume == null) {
            movieDetailsActivity.h.M.setVisibility(8);
            movieDetailsActivity.h.V.setVisibility(8);
            movieDetailsActivity.h.K.setVisibility(8);
            movieDetailsActivity.h.N.setVisibility(8);
            return;
        }
        movieDetailsActivity.h.N.setVisibility(8);
        if (resume.s() == null || movieDetailsActivity.f57893s.c().x() == null || movieDetailsActivity.f57893s.c().x().intValue() != resume.z() || !resume.q().equals(u.p(movieDetailsActivity))) {
            movieDetailsActivity.h.M.setProgress(0);
            movieDetailsActivity.h.M.setVisibility(8);
        } else {
            movieDetailsActivity.h.f75050s.setText(movieDetailsActivity.B.p0());
            movieDetailsActivity.h.V.setText(u.l(n0.f(resume, resume.r().intValue()), true));
            movieDetailsActivity.h.M.setProgress((int) ((resume.s().intValue() * 100.0d) / resume.r().intValue()));
        }
        if (resume.s() == null || movieDetailsActivity.f57893s.c().x().intValue() != resume.z()) {
            movieDetailsActivity.h.M.setVisibility(8);
            movieDetailsActivity.h.V.setVisibility(8);
            movieDetailsActivity.h.K.setVisibility(8);
        } else {
            movieDetailsActivity.h.M.setVisibility(0);
            movieDetailsActivity.h.V.setVisibility(0);
            movieDetailsActivity.h.K.setVisibility(0);
        }
    }

    public static void H(MovieDetailsActivity movieDetailsActivity) {
        if (movieDetailsActivity.isFinishing()) {
            return;
        }
        t8.d.c(movieDetailsActivity, movieDetailsActivity.getString(R.string.adblockmsg));
    }

    public final void I(String str) {
        if (l0.f(this.f57893s) != 1 && !z5.a.a(this) && this.f57887l.b().T1() == 1) {
            UnityAds.load(this.f57887l.b().P1(), new z(this));
        }
        if (str != null) {
            this.f57886j.a(str);
        } else {
            this.f57886j.a(this.B.getId());
        }
        if (!this.f57892r) {
            finishAffinity();
        }
        this.f57886j.f58536d.observe(this, new com.movieblast.ui.downloadmanager.ui.settings.a(this, 4));
    }

    public final void J() {
        if (this.A == null) {
            RewardedAd.load(this, this.f57887l.b().r(), new AdRequest.Builder().build(), new i7.k(this));
        }
    }

    public final void K(String str) throws ParseException {
        if (str == null || str.trim().isEmpty()) {
            this.h.S.setText("");
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy");
        if (this.k.getString(this.f57895u, this.f57896v).equals(this.f57896v)) {
            finishAffinity();
        }
        this.h.S.setText(simpleDateFormat2.format(simpleDateFormat.parse(str)));
    }

    public final void L(Media media) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.dialog_downloads_list);
        int i2 = 0;
        dialog.setCancelable(false);
        WindowManager.LayoutParams g2 = j0.g(dialog.getWindow(), 0);
        k0.o(dialog, g2);
        g2.gravity = 80;
        g2.width = -1;
        g2.height = -1;
        RecyclerView recyclerView = (RecyclerView) dialog.findViewById(R.id.rv_servers);
        TextView textView = (TextView) dialog.findViewById(R.id.movietitle);
        h hVar = new h();
        textView.setText(media.p0());
        List<o5.a> y3 = this.f57887l.b().z1() == 1 ? media.y() : media.y0();
        Download download = this.D;
        m mVar = this.f57889o;
        h7.e eVar = this.f57887l;
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"stream", "watch", "best"};
        Iterator<o5.a> it = y3.iterator();
        while (true) {
            int i10 = 3;
            if (!it.hasNext()) {
                hVar.k = arrayList;
                hVar.f67992l = download;
                hVar.n = this;
                hVar.f67995p = media;
                hVar.f67993m = mVar;
                hVar.f67996q = eVar;
                hVar.notifyDataSetChanged();
                recyclerView.setLayoutManager(new GridLayoutManager(this, 1));
                recyclerView.addItemDecoration(new o(3, u.h(this, 0)));
                recyclerView.setAdapter(hVar);
                dialog.show();
                dialog.getWindow().setAttributes(g2);
                dialog.findViewById(R.id.bt_close).setOnClickListener(new v0(dialog, 6));
                dialog.show();
                dialog.getWindow().setAttributes(g2);
                return;
            }
            o5.a next = it.next();
            String l4 = next.l();
            while (true) {
                if (i2 >= i10) {
                    arrayList.add(next);
                    break;
                }
                String str = strArr[i2];
                if (l4 == null || !l4.toLowerCase().contains(str.toLowerCase())) {
                    i2++;
                    i10 = 3;
                }
            }
            i2 = 0;
        }
    }

    public final void M(Media media, boolean z2) {
        if (this.f57887l.b().f1() != null && i.s(this.f57887l, "adblocker")) {
            this.N.e();
        }
        LevelPlayRewardedAd levelPlayRewardedAd = new LevelPlayRewardedAd(this.f57887l.b().X0());
        levelPlayRewardedAd.setListener(new a(levelPlayRewardedAd, z2, media));
        levelPlayRewardedAd.loadAd();
        if (this.f57887l.b().f1() == null || i.s(this.f57887l, "adblocker")) {
            Toast.makeText(this, "Loading ad, please wait...", 1).show();
        } else if (!z2) {
            L(media);
        } else {
            x5.b.c(this);
            P(media);
        }
    }

    public final void N(Media media, boolean z2) {
        if (this.f57887l.b().f1() != null && i.s(this.f57887l, "adblocker")) {
            this.N.e();
        }
        LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(this.f57887l.b().V0());
        levelPlayInterstitialAd.setListener(new b(levelPlayInterstitialAd, z2, media));
        levelPlayInterstitialAd.loadAd();
        if (this.f57887l.b().f1() == null || i.s(this.f57887l, "adblocker")) {
            Toast.makeText(this, "Loading ad, please wait...", 1).show();
        } else if (!z2) {
            L(media);
        } else {
            x5.b.c(this);
            P(media);
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void O(String str) {
        this.h.N.setVisibility(0);
        if (this.f57887l.b().u1() == 1) {
            if (this.k.getBoolean("main_account", false)) {
                this.f57889o.f74035i.c(Integer.parseInt(str)).observe(this, new b7.c(this, 3));
                return;
            } else {
                Integer b10 = this.f57887l.b().r1() == 1 ? this.f57893s.b().b() : this.f57893s.c().x();
                this.f57889o.f74035i.d(Integer.parseInt(str), b10.intValue()).observe(this, new b7.c(this, 3));
                return;
            }
        }
        this.h.N.setVisibility(0);
        MovieDetailViewModel movieDetailViewModel = this.f57886j;
        an.b f2 = m0.f(movieDetailViewModel.f58533a.f74036j.p1(str, movieDetailViewModel.f58534b.b().f70498a).f(jn.a.f68260b));
        MutableLiveData<Resume> mutableLiveData = movieDetailViewModel.f58538i;
        Objects.requireNonNull(mutableLiveData);
        xm.f fVar = new xm.f(new r8.b(mutableLiveData, 1), new androidx.paging.h(movieDetailViewModel, 12));
        f2.b(fVar);
        movieDetailViewModel.f58535c.b(fVar);
        this.f57886j.f58538i.observe(this, new r1(this, 5));
    }

    public final void P(final Media media) {
        if (this.f57887l.b().X1() == 1) {
            String str = "https://vidsrc.xyz/embed/movie/" + media.K();
            Intent intent = new Intent(this, (Class<?>) EmbedActivity.class);
            intent.putExtra("link", str);
            startActivity(intent);
            return;
        }
        if (media.y0() == null && media.y0().isEmpty()) {
            t8.d.e(this);
            return;
        }
        if (this.f57887l.b().A1() == 1) {
            String[] strArr = new String[media.y0().size()];
            for (int i2 = 0; i2 < media.y0().size(); i2++) {
                strArr[i2] = this.f57887l.b().A0() == 1 ? media.y0().get(i2).l() + " - " + media.y0().get(i2).h() : media.y0().get(i2).l();
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.MyAlertDialogTheme);
            builder.setTitle(getString(R.string.select_qualities));
            builder.setCancelable(true);
            builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: i7.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    int i11 = MovieDetailsActivity.O;
                    MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
                    movieDetailsActivity.getClass();
                    Media media2 = media;
                    if (media2.y0().get(i10).f() != null && !media2.y0().get(i10).f().isEmpty()) {
                        t8.c.f78949o = media2.y0().get(i10).f();
                    }
                    if (media2.y0().get(i10).n() != null && !media2.y0().get(i10).n().isEmpty()) {
                        t8.c.f78950p = media2.y0().get(i10).n();
                    }
                    if (media2.y0().get(i10).d() == 1) {
                        String i12 = media2.y0().get(i10).i();
                        Intent intent2 = new Intent(movieDetailsActivity, (Class<?>) EmbedActivity.class);
                        intent2.putExtra("link", i12);
                        movieDetailsActivity.startActivity(intent2);
                        return;
                    }
                    if (media2.y0().get(i10).m() == 1) {
                        o5.a aVar = media2.y0().get(i10);
                        i1.b bVar = movieDetailsActivity.f57890p;
                        bVar.f66272b = new y(movieDetailsActivity, media2, i10, aVar);
                        bVar.b(aVar.i());
                        return;
                    }
                    CastSession castSession = movieDetailsActivity.G;
                    if (castSession != null && castSession.c()) {
                        String i13 = media2.y0().get(i10).i();
                        if (!i13.startsWith(ProxyConfig.MATCH_HTTP)) {
                            String concat = DtbConstants.HTTPS.concat(i13);
                            i13 = (movieDetailsActivity.f57887l.b().f1() == null || !android.support.v4.media.session.i.s(movieDetailsActivity.f57887l, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                        }
                        movieDetailsActivity.T(media2, i13);
                        return;
                    }
                    if (movieDetailsActivity.f57887l.b().Y1() == 1) {
                        String i14 = media2.y0().get(i10).i();
                        if (!i14.startsWith(ProxyConfig.MATCH_HTTP)) {
                            String concat2 = DtbConstants.HTTPS.concat(i14);
                            i14 = (movieDetailsActivity.f57887l.b().f1() == null || !android.support.v4.media.session.i.s(movieDetailsActivity.f57887l, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                        }
                        if (movieDetailsActivity.f57887l.b().f1() != null && android.support.v4.media.session.i.s(movieDetailsActivity.f57887l, "linkcheck")) {
                            a7.i.p(i14);
                        }
                        movieDetailsActivity.V(media2, i14, media2.y0().get(i10));
                        return;
                    }
                    String i15 = media2.y0().get(i10).i();
                    if (!i15.startsWith(ProxyConfig.MATCH_HTTP)) {
                        String concat3 = DtbConstants.HTTPS.concat(i15);
                        i15 = (movieDetailsActivity.f57887l.b().f1() == null || !android.support.v4.media.session.i.s(movieDetailsActivity.f57887l, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : x5.d.a(concat3);
                    }
                    if (movieDetailsActivity.f57887l.b().f1() != null && android.support.v4.media.session.i.s(movieDetailsActivity.f57887l, "linkcheck")) {
                        a7.i.p(i15);
                    }
                    movieDetailsActivity.U(media2, i15, media2.y0().get(i10));
                }
            });
            builder.show();
            return;
        }
        if (media.y0().get(0).f() != null && !media.y0().get(0).f().isEmpty()) {
            t8.c.f78949o = media.y0().get(0).f();
        }
        if (media.y0().get(0).n() != null && !media.y0().get(0).n().isEmpty()) {
            t8.c.f78950p = media.y0().get(0).n();
        }
        if (media.y0().get(0).d() == 1) {
            String i10 = media.y0().get(0).i();
            Intent intent2 = new Intent(this, (Class<?>) EmbedActivity.class);
            intent2.putExtra("link", i10);
            startActivity(intent2);
            return;
        }
        if (media.y0().get(0).m() == 1) {
            o5.a aVar = media.y0().get(0);
            i1.b bVar = this.f57890p;
            bVar.f66272b = new y(this, media, 0, aVar);
            bVar.b(aVar.i());
            return;
        }
        CastSession castSession = this.G;
        if (castSession != null && castSession.c()) {
            String i11 = media.y0().get(0).i();
            if (!i11.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat = DtbConstants.HTTPS.concat(i11);
                i11 = (this.f57887l.b().f1() == null || !i.s(this.f57887l, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
            }
            T(media, i11);
            return;
        }
        if (this.f57887l.b().Y1() == 1) {
            String i12 = media.y0().get(0).i();
            if (!i12.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat2 = DtbConstants.HTTPS.concat(i12);
                i12 = (this.f57887l.b().f1() == null || !i.s(this.f57887l, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
            }
            if (this.f57887l.b().f1() != null && i.s(this.f57887l, "linkcheck")) {
                a7.i.p(i12);
            }
            V(media, i12, media.y0().get(0));
            return;
        }
        String i13 = media.y0().get(0).i();
        if (!i13.startsWith(ProxyConfig.MATCH_HTTP)) {
            String concat3 = DtbConstants.HTTPS.concat(i13);
            i13 = (this.f57887l.b().f1() == null || !i.s(this.f57887l, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : x5.d.a(concat3);
        }
        if (this.f57887l.b().f1() != null && i.s(this.f57887l, "linkcheck")) {
            a7.i.p(i13);
        }
        U(media, i13, media.y0().get(0));
    }

    public final void Q(final Media media, final boolean z2) {
        String a02 = this.f57887l.b().a0();
        if (getString(R.string.applovin).equals(a02)) {
            if (this.I.isReady()) {
                this.I.showAd();
            }
            this.I.setListener(new i7.o(this, z2, media));
            return;
        }
        if (getString(R.string.vungle).equals(a02)) {
            Vungle.loadAd(this.f57887l.b().f2(), new com.movieblast.ui.moviedetails.a(this, z2, media));
            return;
        }
        if (getString(R.string.ironsource).equals(a02)) {
            if (i0.s(this.f57887l, "1")) {
                if (z2) {
                    N(media, z2);
                    return;
                } else {
                    M(media, z2);
                    return;
                }
            }
            if (i0.s(this.f57887l, "2")) {
                N(media, z2);
                return;
            } else {
                M(media, z2);
                return;
            }
        }
        if (getString(R.string.unityads).equals(a02)) {
            if (i0.s(this.f57887l, "1")) {
                if (z2) {
                    S(media, z2);
                    return;
                } else {
                    R(media, z2);
                    return;
                }
            }
            if (i0.s(this.f57887l, "2")) {
                S(media, z2);
                return;
            } else {
                R(media, z2);
                return;
            }
        }
        if (getString(R.string.admob).equals(a02)) {
            RewardedAd rewardedAd = this.A;
            if (rewardedAd == null) {
                u.a(getApplicationContext(), "The rewarded ad wasn't ready yet");
                return;
            } else {
                rewardedAd.setFullScreenContentCallback(new r(this));
                this.A.show(this, new OnUserEarnedRewardListener() { // from class: i7.e
                    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
                    public final void onUserEarnedReward(RewardItem rewardItem) {
                        int i2 = MovieDetailsActivity.O;
                        MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
                        boolean z3 = z2;
                        Media media2 = media;
                        if (z3) {
                            movieDetailsActivity.P(media2);
                        } else {
                            movieDetailsActivity.L(media2);
                        }
                    }
                });
                return;
            }
        }
        if (!getString(R.string.appodeal).equals(a02)) {
            if (getString(R.string.facebook).equals(a02)) {
                InterstitialAd interstitialAd = new InterstitialAd(this, this.f57887l.b().l());
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new q(this, interstitialAd, z2, media)).build());
                return;
            } else {
                if (getString(R.string.wortise).equals(a02)) {
                    this.J.showAd();
                    this.J.setListener(new n(this, z2, media));
                    return;
                }
                return;
            }
        }
        Appodeal.show(this, 128);
        Appodeal.setRewardedVideoCallbacks(new s(this, z2, media));
        if (this.f57887l.b().f1() == null || i.s(this.f57887l, "adblocker")) {
            Toast.makeText(this, "Loading ad, please wait...", 1).show();
        } else if (!z2) {
            L(media);
        } else {
            x5.b.c(this);
            P(media);
        }
    }

    public final void R(Media media, boolean z2) {
        if (this.f57887l.b().f1() != null && i.s(this.f57887l, "adblocker")) {
            this.N.e();
        }
        UnityAds.load(this.f57887l.b().Q1(), new d(z2, media));
        if (this.f57887l.b().f1() == null || i.s(this.f57887l, "adblocker")) {
            Toast.makeText(this, "Loading ad, please wait...", 1).show();
        } else if (!z2) {
            L(media);
        } else {
            x5.b.c(this);
            P(media);
        }
    }

    public final void S(Media media, boolean z2) {
        if (this.f57887l.b().f1() != null && i.s(this.f57887l, "adblocker")) {
            this.N.e();
        }
        UnityAds.load(this.f57887l.b().P1(), new c(z2, media));
        if (this.f57887l.b().f1() == null || i.s(this.f57887l, "adblocker")) {
            Toast.makeText(this, "Loading ad, please wait...", 1).show();
        } else if (!z2) {
            L(media);
        } else {
            x5.b.c(this);
            P(media);
        }
    }

    public final void T(final Media media, final String str) {
        String str2;
        String str3 = this.C;
        LinearLayout linearLayout = this.h.f75040d;
        MutableLiveData<String> mutableLiveData = u.f78984a;
        MediaMetadata mediaMetadata = new MediaMetadata(1);
        mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", media.p0());
        mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", str3);
        mediaMetadata.j1(new WebImage(0, 0, Uri.parse(media.U())));
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < media.k0().size()) {
            int i10 = i2 + 1;
            MediaTrack.Builder builder = new MediaTrack.Builder(i10);
            builder.e = media.k0().get(i2).a();
            builder.b(1);
            builder.f33745c = media.k0().get(i2).b();
            builder.f = media.k0().get(i2).a();
            String c2 = media.k0().get(i2).c();
            c2.getClass();
            switch (c2) {
                case "ass":
                case "ssa":
                    str2 = MimeTypes.TEXT_SSA;
                    break;
                case "vtt":
                    str2 = MimeTypes.TEXT_VTT;
                    break;
                case "xml":
                case "dfxp":
                case "ttml":
                    str2 = MimeTypes.APPLICATION_TTML;
                    break;
                default:
                    str2 = MimeTypes.APPLICATION_SUBRIP;
                    break;
            }
            builder.f33746d = str2;
            arrayList.add(builder.a());
            i2 = i10;
        }
        MediaInfo.Builder builder2 = new MediaInfo.Builder(str);
        builder2.b(1);
        builder2.f33661c = mediaMetadata;
        builder2.e = arrayList;
        final MediaInfo a10 = builder2.a();
        CastSession c10 = CastContext.f(this).d().c();
        if (c10 == null || !c10.c()) {
            vt.a.a("TAG").h("showQueuePopup(): not connected to a cast device", new Object[0]);
            return;
        }
        final RemoteMediaClient j10 = c10.j();
        if (j10 == null) {
            vt.a.a("TAG").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
            return;
        }
        TextTrackStyle textTrackStyle = new TextTrackStyle();
        textTrackStyle.f33756d = -16776961;
        textTrackStyle.f33758i = -16711936;
        textTrackStyle.f33755c = SupportMenu.CATEGORY_MASK;
        textTrackStyle.f33757g = InputDeviceCompat.SOURCE_ANY;
        j10.F(textTrackStyle).setResultCallback(new p());
        s7.a b10 = s7.a.b(this);
        PopupMenu popupMenu = new PopupMenu(this, linearLayout);
        popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: t8.q
            /* JADX WARN: Removed duplicated region for block: B:15:0x00a2  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x00b5  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x00c2  */
            @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onMenuItemClick(android.view.MenuItem r14) {
                /*
                    r13 = this;
                    r0 = 0
                    r1 = 1
                    android.content.Context r2 = r1
                    s7.a r3 = s7.a.b(r2)
                    com.google.android.gms.cast.MediaQueueItem$Builder r4 = new com.google.android.gms.cast.MediaQueueItem$Builder
                    com.google.android.gms.cast.MediaInfo r5 = r2
                    r4.<init>(r5)
                    r4.b()
                    r4.c()
                    com.google.android.gms.cast.MediaQueueItem r4 = r4.a()
                    com.google.android.gms.cast.MediaQueueItem[] r5 = new com.google.android.gms.cast.MediaQueueItem[r1]
                    r5[r0] = r4
                    boolean r6 = r3.h
                    java.util.concurrent.CopyOnWriteArrayList r7 = r3.f75661b
                    com.google.android.gms.cast.framework.media.RemoteMediaClient r8 = r3
                    r9 = 2131361868(0x7f0a004c, float:1.83435E38)
                    r10 = 2131361887(0x7f0a005f, float:1.834354E38)
                    if (r6 == 0) goto L49
                    int r6 = r7.size()
                    if (r6 <= 0) goto L49
                    int r3 = r14.getItemId()
                    if (r3 == r10) goto L3d
                    int r3 = r14.getItemId()
                    if (r3 != r9) goto Lca
                L3d:
                    com.google.android.gms.cast.MediaQueueItem[] r3 = u7.b.a(r7, r4)
                    int r4 = r7.size()
                    r8.v(r3, r4)
                    goto L60
                L49:
                    int r6 = r7.size()
                    if (r6 != 0) goto L53
                    r8.v(r5, r0)
                    goto L60
                L53:
                    com.google.android.gms.cast.MediaQueueItem r6 = r3.e
                    int r6 = r6.f33700c
                    int r11 = r14.getItemId()
                    if (r11 != r10) goto L62
                    r8.s(r4, r6)
                L60:
                    r3 = 0
                    goto L9c
                L62:
                    int r11 = r14.getItemId()
                    r12 = 2131361886(0x7f0a005e, float:1.8343537E38)
                    if (r11 != r12) goto L8c
                    int r6 = r3.d(r6)
                    int r7 = r7.size()
                    int r7 = r7 - r1
                    if (r6 != r7) goto L7a
                    r8.r(r4)
                    goto L84
                L7a:
                    int r6 = r6 + r1
                    com.google.android.gms.cast.MediaQueueItem r3 = r3.c(r6)
                    int r3 = r3.f33700c
                    r8.t(r5, r3)
                L84:
                    r3 = 2131955330(0x7f130e82, float:1.9547184E38)
                    java.lang.String r3 = r2.getString(r3)
                    goto L9c
                L8c:
                    int r3 = r14.getItemId()
                    if (r3 != r9) goto Lca
                    r8.r(r4)
                    r3 = 2131955331(0x7f130e83, float:1.9547186E38)
                    java.lang.String r3 = r2.getString(r3)
                L9c:
                    int r4 = r14.getItemId()
                    if (r4 != r10) goto Lac
                    android.content.Intent r4 = new android.content.Intent
                    java.lang.Class<com.movieblast.ui.player.cast.ExpandedControlsActivity> r5 = com.movieblast.ui.player.cast.ExpandedControlsActivity.class
                    r4.<init>(r2, r5)
                    r2.startActivity(r4)
                Lac:
                    int r14 = r14.getItemId()
                    r4 = 2131361888(0x7f0a0060, float:1.8343541E38)
                    if (r14 != r4) goto Lbc
                    java.lang.String r14 = r4
                    com.movieblast.data.local.entity.Media r4 = r5
                    t8.u.c0(r2, r14, r4)
                Lbc:
                    boolean r14 = android.text.TextUtils.isEmpty(r3)
                    if (r14 != 0) goto Lc9
                    android.widget.Toast r14 = android.widget.Toast.makeText(r2, r3, r0)
                    r14.show()
                Lc9:
                    r0 = r1
                Lca:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: t8.q.onMenuItemClick(android.view.MenuItem):boolean");
            }
        });
        popupMenu.show();
    }

    public final void U(Media media, String str, o5.a aVar) {
        String l4 = aVar == null ? "" : aVar.l();
        String str2 = this.C;
        h7.e eVar = this.f57887l;
        MutableLiveData<String> mutableLiveData = u.f78984a;
        int g2 = eVar.b().X1() == 1 ? 1 : aVar.g();
        String c2 = eVar.b().X1() == 1 ? null : aVar.c();
        String b10 = eVar.b().X1() == 1 ? null : aVar.b();
        int a10 = eVar.b().X1() == 1 ? 0 : aVar.a();
        Intent intent = new Intent(this, (Class<?>) EasyPlexMainPlayer.class);
        intent.putExtra("easyplex_media_key", k5.a.c(media.getId(), null, l4, "0", media.p0(), str, media.q(), null, null, null, null, null, null, null, null, null, Integer.valueOf(media.V()), g2, media.K(), media.U(), media.H().intValue(), media.i0().intValue(), str2, null, media.C0(), c2, b10, a10));
        intent.putExtra("movie", media);
        startActivity(intent);
        Iterator<Genre> it = media.G().iterator();
        while (it.hasNext()) {
            this.C = it.next().getName();
        }
        t8.i.b(media, this.f57893s, this.f57889o, this.C, this.f57894t, this.f57887l);
    }

    public final void V(Media media, String str, o5.a aVar) {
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
        linearLayout.setOnClickListener(new c7.h(dialog, media, this, str, aVar));
        linearLayout2.setOnClickListener(new c7.i(dialog, media, this, str, aVar));
        linearLayout4.setOnClickListener(new j(dialog, media, this, str, aVar));
        linearLayout3.setOnClickListener(new w1(dialog, media, this, str, aVar));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
        dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.y(dialog, 3));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(@NonNull KeyEvent keyEvent) {
        if (this.E != null) {
            CastContext.g();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        com.kaopiz.kprogresshud.b.a(this);
        super.onCreate(bundle);
        u.Q(this);
        u.o(this, true, 0);
        i3 i3Var = (i3) DataBindingUtil.setContentView(this, R.layout.item_movie_detail);
        this.h = i3Var;
        i3Var.a(this.f57898x);
        this.f57898x.f73676r.set(Boolean.valueOf(this.f57887l.b().B0() == 1));
        Intent intent = getIntent();
        this.B = (Media) (Build.VERSION.SDK_INT >= 33 ? intent.getParcelableExtra("movie", Media.class) : intent.getParcelableExtra("movie"));
        String stringExtra = intent.getStringExtra("id");
        if (this.f57887l.b().w1() == 1) {
            this.h.f75040d.setVisibility(8);
            this.h.L.setVisibility(8);
            this.h.f75048q.setVisibility(8);
        }
        String a02 = this.f57887l.b().a0();
        if (this.f57887l.b().D() != null && !this.f57887l.b().D().isEmpty()) {
            MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(this.f57887l.b().D(), this);
            this.f57881b = maxInterstitialAd;
            maxInterstitialAd.loadAd();
        }
        if (getString(R.string.wortise).equals(a02)) {
            com.wortise.res.rewarded.RewardedAd rewardedAd = new com.wortise.res.rewarded.RewardedAd(this, this.f57887l.b().q2());
            this.J = rewardedAd;
            rewardedAd.loadAd();
        } else if (getString(R.string.applovin).equals(a02)) {
            MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(this.f57887l.b().F(), this);
            this.I = maxRewardedAd;
            maxRewardedAd.loadAd();
        } else if (getString(R.string.wortise).equals(a02)) {
            com.wortise.res.rewarded.RewardedAd rewardedAd2 = new com.wortise.res.rewarded.RewardedAd(this, this.f57887l.b().p2());
            this.J = rewardedAd2;
            rewardedAd2.loadAd();
        } else if (getString(R.string.vungle).equals(a02)) {
            Vungle.loadAd(this.f57887l.b().f2(), new i7.p());
        }
        com.kaopiz.kprogresshud.d a10 = com.kaopiz.kprogresshud.d.a(this);
        a10.d();
        a10.c();
        d.a aVar = a10.f53278a;
        aVar.setCancelable(false);
        aVar.setOnCancelListener(null);
        a10.f = 1;
        a10.f53280c = 1;
        a10.f53279b = 0.8f;
        this.N = a10;
        if (r7.a.a(this)) {
            try {
                this.E = CastContext.f(this);
                this.H = new t(this, 16);
            } catch (Exception e2) {
                this.E = null;
                vt.a.a("Cast").d(e2, "Cast module unavailable", new Object[0]);
            }
        }
        this.f57886j = (MovieDetailViewModel) new ViewModelProvider(this, this.f57885i).get(MovieDetailViewModel.class);
        this.f57883d = (LoginViewModel) new ViewModelProvider(this, this.f57885i).get(LoginViewModel.class);
        this.h.F.setVisibility(0);
        this.h.f75057z.setVisibility(8);
        this.h.f75040d.setVisibility(8);
        this.h.Q.setVisibility(8);
        I(stringExtra);
        this.h.H.setNestedScrollingEnabled(false);
        this.h.H.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.h.H.addItemDecoration(new o(1, u.h(this, 0)));
        if (this.f57887l.b().r() != null) {
            J();
        }
        if (this.f57887l.b().n0() != 1) {
            this.h.f75054w.setVisibility(8);
            this.h.n.setVisibility(8);
        }
        if (x5.a.b(this) && this.f57887l.b().f1() != null && i.s(this.f57887l, "dnswarn")) {
            t8.d.c(this, getString(R.string.dns_warn_msg));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        i3 i3Var = this.h;
        if (i3Var != null && this.M != null && i3Var.f75057z.getViewTreeObserver().isAlive()) {
            this.h.f75057z.getViewTreeObserver().removeOnScrollChangedListener(this.M);
        }
        com.kaopiz.kprogresshud.d dVar = this.N;
        if (dVar != null) {
            dVar.b();
        }
        this.h.f75042i.removeAllViews();
        this.h.f75042i.removeAllViewsInLayout();
        if (this.I != null) {
            this.I = null;
        }
        if (this.B != null) {
            this.B = null;
        }
        Appodeal.destroy(4);
        LevelPlayBannerAdView levelPlayBannerAdView = u.k;
        if (levelPlayBannerAdView != null) {
            levelPlayBannerAdView.destroy();
            u.k = null;
        }
        com.bumptech.glide.c.b(this).a();
        a6.b bVar = this.L;
        if (bVar != null) {
            this.K.removeCallbacks(bVar);
        }
        this.h = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        t tVar;
        CastContext castContext = this.E;
        if (castContext != null && (tVar = this.H) != null) {
            castContext.h(tVar);
            this.E.d().e(this.F, CastSession.class);
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        t tVar;
        u.w(this.f57887l.b().H0(), this);
        CastContext castContext = this.E;
        if (castContext != null && (tVar = this.H) != null) {
            castContext.a(tVar);
            this.E.d().a(this.F, CastSession.class);
            if (this.G == null) {
                this.G = CastContext.f(this).d().c();
            }
        }
        O(this.B.getId());
        super.onResume();
    }

    public class e implements rm.h<k5.b> {
        public e() {
        }

        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        public final void onError(@NotNull Throwable th2) {
        }

        @Override // rm.h
        public final void onNext(@NotNull k5.b bVar) {
            MovieDetailsActivity movieDetailsActivity = MovieDetailsActivity.this;
            u.a(movieDetailsActivity.getApplicationContext(), movieDetailsActivity.getString(R.string.remove_watch_list));
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }

    public class f implements rm.h<k5.b> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Media f57918b;

        public f(Media media) {
            this.f57918b = media;
        }

        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        public final void onError(@NotNull Throwable th2) {
        }

        @Override // rm.h
        public final void onNext(@NotNull k5.b bVar) {
            u.a(MovieDetailsActivity.this.getApplicationContext(), "Added " + this.f57918b.p0() + " To Watchlist");
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }
}
