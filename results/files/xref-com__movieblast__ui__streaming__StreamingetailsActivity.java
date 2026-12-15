package com.movieblast.ui.streaming;

import a6.a0;
import a6.a2;
import a6.g1;
import a6.j0;
import a6.k0;
import a6.l0;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import b7.t0;
import c7.e0;
import c7.q1;
import com.applovin.impl.ov;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.appodeal.ads.Appodeal;
import com.appodeal.ads.RewardedVideoCallbacks;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.framework.CastButtonFactory;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.IntroductoryOverlay;
import com.google.android.gms.cast.framework.SessionManagerListener;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.internal.cast.zzbk;
import com.google.android.gms.internal.cast.zzpm;
import com.google.android.gms.internal.cast.zzr;
import com.ironsource.L6;
import com.movieblast.R;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.local.entity.Stream;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.ui.player.cast.queue.ui.QueueListViewActivity;
import com.movieblast.ui.player.cast.settings.CastPreference;
import com.movieblast.ui.viewmodels.LoginViewModel;
import com.movieblast.ui.viewmodels.StreamingDetailViewModel;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener;
import com.vungle.ads.BuildConfig;
import com.vungle.warren.AdConfig;
import com.vungle.warren.LoadAdCallback;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.Vungle;
import com.vungle.warren.error.VungleException;
import s5.c4;
import t8.u;

/* loaded from: classes7.dex */
public class StreamingetailsActivity extends AppCompatActivity {
    public static final /* synthetic */ int G = 0;
    public CastSession B;
    public MenuItem C;
    public MenuItem D;
    public zzbk E;
    public a7.j F;

    /* renamed from: b, reason: collision with root package name */
    public MaxRewardedAd f58361b;

    /* renamed from: c, reason: collision with root package name */
    public MaxInterstitialAd f58362c;
    public Stream f;

    /* renamed from: g, reason: collision with root package name */
    public c4 f58364g;
    public String h;

    /* renamed from: i, reason: collision with root package name */
    public RelatedstreamingAdapter f58365i;

    /* renamed from: j, reason: collision with root package name */
    public ViewModelProvider.Factory f58366j;
    public StreamingDetailViewModel k;

    /* renamed from: l, reason: collision with root package name */
    public SharedPreferences f58367l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f58368m;
    public h7.e n;

    /* renamed from: o, reason: collision with root package name */
    public r5.k f58369o;

    /* renamed from: p, reason: collision with root package name */
    public r5.m f58370p;

    /* renamed from: q, reason: collision with root package name */
    public LoginViewModel f58371q;

    /* renamed from: r, reason: collision with root package name */
    public CountDownTimer f58372r;

    /* renamed from: t, reason: collision with root package name */
    public h7.c f58374t;

    /* renamed from: u, reason: collision with root package name */
    public String f58375u;

    /* renamed from: v, reason: collision with root package name */
    public String f58376v;

    /* renamed from: w, reason: collision with root package name */
    public h7.g f58377w;

    /* renamed from: x, reason: collision with root package name */
    public RewardedAd f58378x;

    /* renamed from: y, reason: collision with root package name */
    public Media f58379y;

    /* renamed from: z, reason: collision with root package name */
    public CastContext f58380z;

    /* renamed from: d, reason: collision with root package name */
    public boolean f58363d = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f58373s = false;
    public final SessionManagerListener<CastSession> A = new MySessionManagerListener();

    /* renamed from: com.movieblast.ui.streaming.StreamingetailsActivity$6, reason: invalid class name */
    class AnonymousClass6 implements AdListener {
        @Override // com.facebook.ads.AdListener
        public final void onAdClicked(Ad ad2) {
        }

        @Override // com.facebook.ads.AdListener
        public final void onAdLoaded(Ad ad2) {
        }

        @Override // com.facebook.ads.AdListener
        public final void onError(Ad ad2, AdError adError) {
        }

        @Override // com.facebook.ads.AdListener
        public final void onLoggingImpression(Ad ad2) {
        }
    }

    /* renamed from: com.movieblast.ui.streaming.StreamingetailsActivity$9, reason: invalid class name */
    class AnonymousClass9 implements LoadAdCallback {
        public final void onAdLoad(String str) {
        }

        public final void onError(String str, VungleException vungleException) {
        }
    }

    public class MySessionManagerListener implements SessionManagerListener<CastSession> {
        public MySessionManagerListener() {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final void onSessionEnded(@NonNull CastSession castSession, int i2) {
            CastSession castSession2 = castSession;
            StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
            if (castSession2 == streamingetailsActivity.B) {
                streamingetailsActivity.B = null;
            }
            streamingetailsActivity.invalidateOptionsMenu();
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionEnding(@NonNull CastSession castSession) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionResumeFailed(@NonNull CastSession castSession, int i2) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final void onSessionResumed(@NonNull CastSession castSession, boolean z2) {
            StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
            streamingetailsActivity.B = castSession;
            streamingetailsActivity.invalidateOptionsMenu();
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionResuming(@NonNull CastSession castSession, @NonNull String str) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final void onSessionStartFailed(@NonNull CastSession castSession, int i2) {
            StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
            Toast.makeText(streamingetailsActivity, streamingetailsActivity.getString(R.string.unable_cast), 0).show();
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final void onSessionStarted(@NonNull CastSession castSession, @NonNull String str) {
            StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
            streamingetailsActivity.B = castSession;
            streamingetailsActivity.invalidateOptionsMenu();
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionStarting(@NonNull CastSession castSession) {
        }

        @Override // com.google.android.gms.cast.framework.SessionManagerListener
        public final /* bridge */ /* synthetic */ void onSessionSuspended(@NonNull CastSession castSession, int i2) {
        }
    }

    public static void G(StreamingetailsActivity streamingetailsActivity) {
        if (streamingetailsActivity.isFinishing()) {
            return;
        }
        t8.d.c(streamingetailsActivity, streamingetailsActivity.getString(R.string.adblockmsg));
    }

    public final void H() {
        if (this.f58378x == null) {
            RewardedAd.load(this, this.n.b().r(), new AdRequest.Builder().build(), new RewardedAdLoadCallback() { // from class: com.movieblast.ui.streaming.StreamingetailsActivity.5
                @Override // com.google.android.gms.ads.AdLoadCallback
                public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    streamingetailsActivity.f58378x = null;
                    streamingetailsActivity.getClass();
                }

                @Override // com.google.android.gms.ads.AdLoadCallback
                public final void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    streamingetailsActivity.getClass();
                    streamingetailsActivity.f58378x = rewardedAd;
                }
            });
        }
    }

    public final void I(Media media) {
        if (this.n.b().b1() == 1) {
            if (media.y0() == null || media.y0().isEmpty()) {
                t8.d.e(this);
                return;
            }
            if (media.A0() == 1 && l0.f(this.f58374t) == 1) {
                this.f58377w.b();
                J(media);
                return;
            }
            if (z5.a.a(this)) {
                J(media);
                return;
            }
            if (this.n.b().h2() != 1 || media.A0() == 1 || l0.f(this.f58374t) != 0) {
                if (this.n.b().h2() == 0 && media.A0() == 0) {
                    J(media);
                    return;
                } else if (l0.f(this.f58374t) == 1 && media.A0() == 0) {
                    J(media);
                    return;
                } else {
                    t8.d.h(this);
                    return;
                }
            }
            if (this.n.b().f1() == null || !android.support.v4.media.session.i.s(this.n, "clickcounter")) {
                K(media);
                return;
            }
            x5.b.b(this);
            if (x5.b.f80615a == this.n.b().K()) {
                K(media);
                return;
            } else {
                x5.b.a(this);
                J(media);
                return;
            }
        }
        if (media.M() == null || media.M().isEmpty()) {
            t8.d.e(this);
            return;
        }
        if (media.A0() == 1 && l0.f(this.f58374t) == 1) {
            this.f58377w.b();
            J(media);
            return;
        }
        if (z5.a.a(this)) {
            J(media);
            return;
        }
        if (this.n.b().h2() != 1 || media.A0() == 1 || l0.f(this.f58374t) != 0) {
            if (this.n.b().h2() == 0 && media.A0() == 0) {
                J(media);
                return;
            } else if (l0.f(this.f58374t) == 1 && media.A0() == 0) {
                J(media);
                return;
            } else {
                t8.d.h(this);
                return;
            }
        }
        if (this.n.b().f1() == null || !android.support.v4.media.session.i.s(this.n, "clickcounter")) {
            K(media);
            return;
        }
        x5.b.b(this);
        if (x5.b.f80615a == this.n.b().K()) {
            K(media);
        } else {
            x5.b.a(this);
            J(media);
        }
    }

    @SuppressLint({"StaticFieldLeak"})
    public final void J(Media media) {
        if (this.n.b().b1() == 1) {
            if (media.y0() == null || media.y0().isEmpty()) {
                t8.d.e(this);
                return;
            }
            if (this.n.b().A1() == 1) {
                String[] strArr = new String[media.y0().size()];
                for (int i2 = 0; i2 < media.y0().size(); i2++) {
                    strArr[i2] = media.y0().get(i2).l() + " - " + media.y0().get(i2).h();
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.MyAlertDialogTheme);
                builder.setTitle(getString(R.string.select_qualities));
                builder.setCancelable(true);
                builder.setItems(strArr, new m(0, this, media));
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
                Intent intent = new Intent(this, (Class<?>) EmbedActivity.class);
                intent.putExtra("link", i10);
                startActivity(intent);
                return;
            }
            CastSession castSession = this.B;
            if (castSession != null && castSession.c()) {
                M(media, media.y0().get(0).i());
                return;
            } else if (this.n.b().Y1() == 1) {
                P(media, media.y0().get(0).i(), media.y0().get(0));
                return;
            } else {
                N(media, media.y0().get(0).i(), media.y0().get(0));
                return;
            }
        }
        if (media.M() == null || media.M().isEmpty()) {
            t8.d.e(this);
            return;
        }
        if (media.z() == 1) {
            String M = media.M();
            Intent intent2 = new Intent(this, (Class<?>) EmbedActivity.class);
            intent2.putExtra("link", M);
            startActivity(intent2);
            return;
        }
        CastSession castSession2 = this.B;
        if (castSession2 != null && castSession2.c()) {
            M(media, media.M());
            return;
        }
        if (this.n.b().Y1() != 1) {
            O(media, media.M(), media.J());
            return;
        }
        String M2 = media.M();
        int J = media.J();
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
        linearLayout.setOnClickListener(new e0(this, M2, dialog, 1));
        int i11 = 2;
        linearLayout2.setOnClickListener(new t0(this, M2, i11, dialog));
        linearLayout4.setOnClickListener(new b7.n(this, M2, 4, dialog));
        linearLayout3.setOnClickListener(new g1(J, i11, dialog, this, media, M2));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
        dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.n(dialog, 5));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
    }

    public final void K(final Media media) {
        String a02 = this.n.b().a0();
        if (getString(R.string.applovin).equals(a02)) {
            if (this.f58361b.isReady()) {
                this.f58361b.showAd();
            }
            this.f58361b.setListener(new MaxRewardedAdListener() { // from class: com.movieblast.ui.streaming.StreamingetailsActivity.7
                @Override // com.applovin.mediation.MaxAdListener
                public final void onAdClicked(MaxAd maxAd) {
                }

                @Override // com.applovin.mediation.MaxAdListener
                public final void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
                }

                @Override // com.applovin.mediation.MaxAdListener
                public final void onAdDisplayed(MaxAd maxAd) {
                }

                @Override // com.applovin.mediation.MaxAdListener
                public final void onAdHidden(MaxAd maxAd) {
                }

                @Override // com.applovin.mediation.MaxAdListener
                public final void onAdLoadFailed(String str, MaxError maxError) {
                }

                @Override // com.applovin.mediation.MaxAdListener
                public final void onAdLoaded(MaxAd maxAd) {
                }

                @Override // com.applovin.mediation.MaxRewardedAdListener
                public final void onRewardedVideoCompleted(MaxAd maxAd) {
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    streamingetailsActivity.f58361b.loadAd();
                    streamingetailsActivity.J(media);
                }

                @Override // com.applovin.mediation.MaxRewardedAdListener
                public final void onRewardedVideoStarted(MaxAd maxAd) {
                }

                @Override // com.applovin.mediation.MaxRewardedAdListener
                public final void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
                }
            });
            return;
        }
        if (BuildConfig.OMSDK_PARTNER_NAME.equals(a02)) {
            Vungle.loadAd(this.n.b().f2(), new AnonymousClass9());
            Vungle.playAd(this.n.b().f2(), new AdConfig(), new PlayAdCallback() { // from class: com.movieblast.ui.streaming.StreamingetailsActivity.10
                public final void creativeId(String str) {
                }

                public final void onAdClick(String str) {
                }

                public final void onAdEnd(String str) {
                }

                public final void onAdLeftApplication(String str) {
                }

                public final void onAdRewarded(String str) {
                }

                public final void onAdStart(String str) {
                }

                public final void onAdViewed(String str) {
                }

                public final void onError(String str, VungleException vungleException) {
                }

                public final void onAdEnd(String str, boolean z2, boolean z3) {
                    int i2 = StreamingetailsActivity.G;
                    StreamingetailsActivity.this.J(media);
                }
            });
            return;
        }
        if ("Ironsource".equals(a02)) {
            final LevelPlayRewardedAd levelPlayRewardedAd = new LevelPlayRewardedAd(this.n.b().X0());
            levelPlayRewardedAd.setListener(new LevelPlayRewardedAdListener() { // from class: com.movieblast.ui.streaming.StreamingetailsActivity.8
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
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    if (streamingetailsActivity.n.b().f1() == null || !android.support.v4.media.session.i.s(streamingetailsActivity.n, "adblocker")) {
                        return;
                    }
                    StreamingetailsActivity.G(streamingetailsActivity);
                }

                @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
                public final void onAdDisplayed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                }

                @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
                public final /* synthetic */ void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
                    nh.a.d(this, levelPlayAdInfo);
                }

                @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
                public final void onAdLoadFailed(@NonNull LevelPlayAdError levelPlayAdError) {
                    Log.e("LevelPlayAds", levelPlayAdError.toString());
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    if (streamingetailsActivity.n.b().f1() == null || !android.support.v4.media.session.i.s(streamingetailsActivity.n, "adblocker")) {
                        return;
                    }
                    StreamingetailsActivity.G(streamingetailsActivity);
                }

                @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
                public final void onAdLoaded(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                    levelPlayRewardedAd.showAd(StreamingetailsActivity.this);
                }

                @Override // com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener
                public final void onAdRewarded(@NonNull LevelPlayReward levelPlayReward, @NonNull LevelPlayAdInfo levelPlayAdInfo) {
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    if (streamingetailsActivity.n.b().f1() == null || !android.support.v4.media.session.i.s(streamingetailsActivity.n, "adblocker")) {
                        return;
                    }
                    x5.b.c(streamingetailsActivity);
                    streamingetailsActivity.J(media);
                }
            });
            levelPlayRewardedAd.loadAd();
            if (this.n.b().f1() == null || android.support.v4.media.session.i.s(this.n, "adblocker")) {
                Toast.makeText(this, "Loading ad, please wait...", 1).show();
                return;
            } else {
                x5.b.c(this);
                J(media);
                return;
            }
        }
        if (L6.H1.equals(a02)) {
            UnityAds.load(this.n.b().Q1(), new IUnityAdsLoadListener() { // from class: com.movieblast.ui.streaming.StreamingetailsActivity.14
                @Override // com.unity3d.ads.IUnityAdsLoadListener
                public final void onUnityAdsAdLoaded(String str) {
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    UnityAds.show(streamingetailsActivity, streamingetailsActivity.n.b().Q1(), new IUnityAdsShowListener() { // from class: com.movieblast.ui.streaming.StreamingetailsActivity.14.1
                        @Override // com.unity3d.ads.IUnityAdsShowListener
                        public final void onUnityAdsShowClick(String str2) {
                        }

                        @Override // com.unity3d.ads.IUnityAdsShowListener
                        public final void onUnityAdsShowComplete(String str2, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
                            AnonymousClass14 anonymousClass14 = AnonymousClass14.this;
                            if (StreamingetailsActivity.this.n.b().f1() == null || !android.support.v4.media.session.i.s(StreamingetailsActivity.this.n, "adblocker")) {
                                return;
                            }
                            x5.b.c(StreamingetailsActivity.this);
                            StreamingetailsActivity.this.J(media);
                        }

                        @Override // com.unity3d.ads.IUnityAdsShowListener
                        public final void onUnityAdsShowFailure(String str2, UnityAds.UnityAdsShowError unityAdsShowError, String str3) {
                            j0.p("Ad show failed: ", str3, "MovieDetailsActivity");
                            AnonymousClass14 anonymousClass14 = AnonymousClass14.this;
                            if (StreamingetailsActivity.this.n.b().f1() == null || !android.support.v4.media.session.i.s(StreamingetailsActivity.this.n, "adblocker")) {
                                return;
                            }
                            StreamingetailsActivity.G(StreamingetailsActivity.this);
                        }

                        @Override // com.unity3d.ads.IUnityAdsShowListener
                        public final void onUnityAdsShowStart(String str2) {
                        }
                    });
                }

                @Override // com.unity3d.ads.IUnityAdsLoadListener
                public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
                    j0.p("Ad load failed: ", str2, "MovieDetailsActivity");
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    if (streamingetailsActivity.n.b().f1() == null || !android.support.v4.media.session.i.s(streamingetailsActivity.n, "adblocker")) {
                        return;
                    }
                    StreamingetailsActivity.G(streamingetailsActivity);
                }
            });
            if (this.n.b().f1() == null || android.support.v4.media.session.i.s(this.n, "adblocker")) {
                Toast.makeText(this, "Loading ad, please wait...", 1).show();
                return;
            } else {
                x5.b.c(this);
                J(media);
                return;
            }
        }
        if ("Admob".equals(a02)) {
            RewardedAd rewardedAd = this.f58378x;
            if (rewardedAd == null) {
                Toast.makeText(this, "The rewarded ad wasn't ready yet", 0).show();
                return;
            } else {
                rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.movieblast.ui.streaming.StreamingetailsActivity.12
                    @Override // com.google.android.gms.ads.FullScreenContentCallback
                    public final void onAdDismissedFullScreenContent() {
                        StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                        streamingetailsActivity.f58378x = null;
                        streamingetailsActivity.H();
                    }

                    @Override // com.google.android.gms.ads.FullScreenContentCallback
                    public final void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError adError) {
                        super.onAdFailedToShowFullScreenContent(adError);
                        StreamingetailsActivity.this.f58378x = null;
                    }

                    @Override // com.google.android.gms.ads.FullScreenContentCallback
                    public final void onAdShowedFullScreenContent() {
                    }
                });
                this.f58378x.show(this, new ov(6, this, media));
                return;
            }
        }
        if ("Facebook".equals(a02)) {
            final InterstitialAd interstitialAd = new InterstitialAd(this, this.n.b().l());
            interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new InterstitialAdListener() { // from class: com.movieblast.ui.streaming.StreamingetailsActivity.11
                @Override // com.facebook.ads.AdListener
                public final void onAdClicked(Ad ad2) {
                }

                @Override // com.facebook.ads.AdListener
                public final void onAdLoaded(Ad ad2) {
                    interstitialAd.show();
                }

                @Override // com.facebook.ads.AdListener
                public final void onError(Ad ad2, AdError adError) {
                }

                @Override // com.facebook.ads.InterstitialAdListener
                public final void onInterstitialDismissed(Ad ad2) {
                    int i2 = StreamingetailsActivity.G;
                    StreamingetailsActivity.this.J(media);
                }

                @Override // com.facebook.ads.InterstitialAdListener
                public final void onInterstitialDisplayed(Ad ad2) {
                }

                @Override // com.facebook.ads.AdListener
                public final void onLoggingImpression(Ad ad2) {
                }
            }).build());
        } else if ("Appodeal".equals(a02)) {
            Appodeal.show(this, 128);
            Appodeal.setRewardedVideoCallbacks(new RewardedVideoCallbacks() { // from class: com.movieblast.ui.streaming.StreamingetailsActivity.13
                @Override // com.appodeal.ads.RewardedVideoCallbacks
                public final void onRewardedVideoClicked() {
                }

                @Override // com.appodeal.ads.RewardedVideoCallbacks
                public final void onRewardedVideoClosed(boolean z2) {
                }

                @Override // com.appodeal.ads.RewardedVideoCallbacks
                public final void onRewardedVideoExpired() {
                }

                @Override // com.appodeal.ads.RewardedVideoCallbacks
                public final void onRewardedVideoFailedToLoad() {
                    Log.e("MovieDetailsActivity", "Appodeal Ad load failed");
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    if (streamingetailsActivity.n.b().f1() == null || !android.support.v4.media.session.i.s(streamingetailsActivity.n, "adblocker")) {
                        return;
                    }
                    StreamingetailsActivity.G(streamingetailsActivity);
                }

                @Override // com.appodeal.ads.RewardedVideoCallbacks
                public final void onRewardedVideoFinished(double d10, String str) {
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    if (streamingetailsActivity.n.b().f1() == null || !android.support.v4.media.session.i.s(streamingetailsActivity.n, "adblocker")) {
                        return;
                    }
                    x5.b.c(streamingetailsActivity);
                    streamingetailsActivity.J(media);
                }

                @Override // com.appodeal.ads.RewardedVideoCallbacks
                public final void onRewardedVideoLoaded(boolean z2) {
                }

                @Override // com.appodeal.ads.RewardedVideoCallbacks
                public final void onRewardedVideoShowFailed() {
                    Log.e("MovieDetailsActivity", "Appodeal Ad show failed");
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    if (streamingetailsActivity.n.b().f1() == null || !android.support.v4.media.session.i.s(streamingetailsActivity.n, "adblocker")) {
                        return;
                    }
                    StreamingetailsActivity.G(streamingetailsActivity);
                }

                @Override // com.appodeal.ads.RewardedVideoCallbacks
                public final void onRewardedVideoShown() {
                }
            });
            if (this.n.b().f1() == null || android.support.v4.media.session.i.s(this.n, "adblocker")) {
                Toast.makeText(this, "Loading ad, please wait...", 1).show();
            } else {
                x5.b.c(this);
                J(media);
            }
        }
    }

    public final void L() {
        zzbk zzbkVar = this.E;
        if (zzbkVar != null) {
            zzbkVar.remove();
        }
        MenuItem menuItem = this.C;
        if (menuItem == null || !menuItem.isVisible()) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.movieblast.ui.streaming.j
            @Override // java.lang.Runnable
            public final void run() {
                StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                IntroductoryOverlay.Builder builder = new IntroductoryOverlay.Builder(streamingetailsActivity, streamingetailsActivity.C);
                builder.f33816d = streamingetailsActivity.getString(R.string.introducing_cast);
                builder.f33815c = builder.f33813a.getResources().getColor(R.color.primary);
                builder.f = true;
                builder.e = new a2(streamingetailsActivity, 7);
                zzr.zzb(zzpm.INSTRUCTIONS_VIEW);
                zzbk zzbkVar2 = new zzbk(builder);
                streamingetailsActivity.E = zzbkVar2;
                zzbkVar2.show();
            }
        }, 0L);
    }

    public final void M(Media media, String str) {
        MediaMetadata mediaMetadata = new MediaMetadata(1);
        mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", media.p0());
        mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", this.h);
        mediaMetadata.j1(new WebImage(0, 0, Uri.parse(media.U())));
        MediaInfo.Builder builder = new MediaInfo.Builder(str);
        builder.b(2);
        builder.f33661c = mediaMetadata;
        MediaInfo a10 = builder.a();
        CastSession c2 = CastContext.f(this).d().c();
        if (c2 == null || !c2.c()) {
            vt.a.a("MovieDetailsActivity").h("showQueuePopup(): not connected to a cast device", new Object[0]);
            return;
        }
        RemoteMediaClient j10 = c2.j();
        if (j10 == null) {
            vt.a.a("MovieDetailsActivity").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
            return;
        }
        s7.a b10 = s7.a.b(this);
        PopupMenu popupMenu = new PopupMenu(this, this.f58364g.f74772b);
        popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new q1(this, a10, 2, j10));
        popupMenu.show();
    }

    public final void N(Media media, String str, o5.a aVar) {
        if (aVar.f() != null && !aVar.f().isEmpty()) {
            this.n.b().Z3(aVar.f());
        }
        if (aVar.n() != null && !aVar.n().isEmpty()) {
            this.n.b().k5(aVar.n());
        }
        String U = media.U();
        String name = media.getName();
        Intent intent = new Intent(this, (Class<?>) EasyPlexMainPlayer.class);
        intent.putExtra("easyplex_media_key", k5.a.c(media.getId(), null, null, "streaming", name, str, U, null, null, null, null, null, null, null, null, null, null, aVar.g(), null, null, 0, 0, null, null, 0.0f, aVar.c(), aVar.b(), aVar.a()));
        intent.putExtra("movie", media);
        startActivity(intent);
    }

    public final void O(Media media, String str, int i2) {
        String U = media.U();
        String name = media.getName();
        Intent intent = new Intent(this, (Class<?>) EasyPlexMainPlayer.class);
        intent.putExtra("easyplex_media_key", k5.a.c(media.getId(), null, null, "streaming", name, str, U, null, null, null, null, null, null, null, null, null, null, i2, null, null, 0, 0, null, null, 0.0f, null, null, 0));
        intent.putExtra("movie", media);
        startActivity(intent);
    }

    public final void P(final Media media, final String str, final o5.a aVar) {
        final Dialog dialog = new Dialog(this);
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
        linearLayout.setOnClickListener(new a0(this, str, aVar, dialog, 4));
        linearLayout2.setOnClickListener(new n(this, str, aVar, dialog));
        linearLayout4.setOnClickListener(new o(this, str, dialog, 0));
        linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.movieblast.ui.streaming.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = StreamingetailsActivity.G;
                StreamingetailsActivity.this.N(media, str, aVar);
                dialog.hide();
            }
        });
        dialog.show();
        dialog.getWindow().setAttributes(g2);
        dialog.findViewById(R.id.bt_close).setOnClickListener(new View.OnClickListener() { // from class: com.movieblast.ui.streaming.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = StreamingetailsActivity.G;
                dialog.dismiss();
            }
        });
        dialog.show();
        dialog.getWindow().setAttributes(g2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(@NonNull KeyEvent keyEvent) {
        if (this.f58380z != null) {
            CastContext.g();
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        com.kaopiz.kprogresshud.b.a(this);
        super.onCreate(bundle);
        u.w(this.n.b().H0(), this);
        this.f58364g = (c4) DataBindingUtil.setContentView(this, R.layout.item_stream_detail);
        if (this.n.b().w1() == 1) {
            this.f58364g.f74772b.setVisibility(8);
        }
        if (l0.f(this.f58374t) != 1 && !z5.a.a(this)) {
            String a02 = this.n.b().a0();
            if (this.n.b().D() != null && !this.n.b().D().isEmpty()) {
                MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(this.n.b().D(), this);
                this.f58362c = maxInterstitialAd;
                maxInterstitialAd.loadAd();
            }
            if (getString(R.string.applovin).equals(a02)) {
                MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(this.n.b().F(), this);
                this.f58361b = maxRewardedAd;
                maxRewardedAd.loadAd();
            }
        }
        if (r7.a.a(this)) {
            try {
                this.f58380z = CastContext.f(this);
                this.F = new a7.j(this, 12);
            } catch (Exception e) {
                this.f58380z = null;
                vt.a.a("Cast").d(e, "Cast module unavailable", new Object[0]);
            }
        }
        Intent intent = getIntent();
        Uri data = intent.getData();
        this.f58379y = (Media) (Build.VERSION.SDK_INT >= 33 ? intent.getParcelableExtra("movie", Media.class) : intent.getParcelableExtra("movie"));
        this.k = (StreamingDetailViewModel) new ViewModelProvider(this, this.f58366j).get(StreamingDetailViewModel.class);
        this.f58371q = (LoginViewModel) new ViewModelProvider(this, this.f58366j).get(LoginViewModel.class);
        if (data != null) {
            this.k.a(data.getLastPathSegment());
        } else if (this.f58379y.getId() != null) {
            this.k.a(this.f58379y.getId());
        }
        this.f58364g.f74786u.setVisibility(0);
        this.f58364g.f74781p.setVisibility(8);
        this.f58364g.f74772b.setVisibility(8);
        if (l0.f(this.f58374t) != 1 && !z5.a.a(this) && this.n.b().T1() == 1) {
            UnityAds.load(this.n.b().P1(), new IUnityAdsLoadListener() { // from class: com.movieblast.ui.streaming.StreamingetailsActivity.1
                @Override // com.unity3d.ads.IUnityAdsLoadListener
                public final void onUnityAdsAdLoaded(String str) {
                    StreamingetailsActivity streamingetailsActivity = StreamingetailsActivity.this;
                    u.J(streamingetailsActivity, streamingetailsActivity.n.b().T1(), streamingetailsActivity.n.b().R1(), streamingetailsActivity.n);
                }

                @Override // com.unity3d.ads.IUnityAdsLoadListener
                public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
                }
            });
        }
        this.k.e.observe(this, new l(this, 0));
        new j7.h();
        if (this.n.b().r() != null) {
            H();
        }
        u.o(this, true, 0);
        u.Q(this);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        getMenuInflater().inflate(R.menu.menu, menu);
        this.C = CastButtonFactory.a(getApplicationContext(), menu);
        this.D = menu.findItem(R.id.action_show_queue);
        L();
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f58364g.f.removeAllViews();
        this.f58364g.f.removeAllViewsInLayout();
        if (this.f58378x != null) {
            this.f58378x = null;
        }
        LevelPlayBannerAdView levelPlayBannerAdView = u.k;
        if (levelPlayBannerAdView != null) {
            levelPlayBannerAdView.destroy();
            u.k = null;
        }
        Appodeal.destroy(4);
        com.bumptech.glide.c.b(this).a();
        this.f58364g = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_settings) {
            startActivity(new Intent(this, (Class<?>) CastPreference.class));
            return true;
        }
        if (menuItem.getItemId() != R.id.action_show_queue) {
            return true;
        }
        startActivity(new Intent(this, (Class<?>) QueueListViewActivity.class));
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        a7.j jVar;
        CastContext castContext = this.f58380z;
        if (castContext != null && (jVar = this.F) != null) {
            castContext.h(jVar);
            this.f58380z.d().e(this.A, CastSession.class);
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final boolean onPrepareOptionsMenu(Menu menu) {
        MenuItem findItem = menu.findItem(R.id.action_show_queue);
        CastSession castSession = this.B;
        boolean z2 = false;
        findItem.setVisible(castSession != null && castSession.c());
        MenuItem findItem2 = menu.findItem(R.id.action_settings);
        CastSession castSession2 = this.B;
        if (castSession2 != null && castSession2.c()) {
            z2 = true;
        }
        findItem2.setVisible(z2);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        a7.j jVar;
        CastContext castContext = this.f58380z;
        if (castContext != null && (jVar = this.F) != null) {
            castContext.a(jVar);
            this.f58380z.d().a(this.A, CastSession.class);
            if (this.B == null) {
                this.B = CastContext.f(this).d().c();
            }
        }
        MenuItem menuItem = this.D;
        if (menuItem != null) {
            CastSession castSession = this.B;
            menuItem.setVisible(castSession != null && castSession.c());
        }
        super.onResume();
    }
}
