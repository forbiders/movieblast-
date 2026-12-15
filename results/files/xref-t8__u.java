package t8;

import a6.j0;
import a6.k0;
import a6.m0;
import a6.w0;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationManager;
import android.app.TaskStackBuilder;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.mediarouter.media.MediaControlIntent;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.internal.AssetHelper;
import b7.n0;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.appodeal.ads.Appodeal;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.material.appbar.AppBarLayout;
import com.ironsource.L6;
import com.ironsource.U3;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.movieblast.R;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.episode.LatestEpisodes;
import com.movieblast.ui.animes.AnimeDetailsActivity;
import com.movieblast.ui.base.BaseActivity;
import com.movieblast.ui.moviedetails.MovieDetailsActivity;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.seriedetails.EpisodeDetailsActivity;
import com.movieblast.ui.seriedetails.SerieDetailsActivity;
import com.movieblast.ui.streaming.StreamingetailsActivity;
import com.stringcare.library.SC;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import com.vungle.warren.AdConfig;
import com.vungle.warren.BannerAdConfig;
import com.vungle.warren.Banners;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.Vungle;
import com.vungle.warren.error.VungleException;
import com.wortise.res.banner.BannerAd;
import i1.b;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import s5.c4;
import s5.e2;
import s5.i3;
import s5.l7;

/* loaded from: classes7.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final MutableLiveData<String> f78984a = new MutableLiveData<>();

    /* renamed from: b, reason: collision with root package name */
    public static long f78985b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f78986c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f78987d = 0;
    public static int e = 0;
    public static int f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static int f78988g = 0;
    public static int h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static int f78989i = 0;

    /* renamed from: j, reason: collision with root package name */
    public static String f78990j = "";
    public static LevelPlayBannerAdView k;

    /* renamed from: l, reason: collision with root package name */
    public static final PagedList.Config f78991l;

    /* renamed from: m, reason: collision with root package name */
    public static String f78992m;
    public static final StringBuilder n;

    /* renamed from: o, reason: collision with root package name */
    @SuppressLint({"ConstantLocale"})
    public static final Formatter f78993o;

    public class d implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f78997a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f78998b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f78999c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f79000d;

        public d(Context context, String str, String str2, String str3) {
            this.f78997a = context;
            this.f78998b = str;
            this.f78999c = str2;
            this.f79000d = str3;
        }

        @Override // i1.b.a
        public final void a(final ArrayList<k1.a> arrayList, boolean z2) {
            final String str = this.f78999c;
            final String str2 = this.f78998b;
            final Context context = this.f78997a;
            if (!z2) {
                u.u(context, str2, arrayList.get(0).f68415c, str);
                return;
            }
            if (arrayList == null) {
                Toast.makeText(context, "NULL", 0).show();
                return;
            }
            CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                charSequenceArr[i2] = arrayList.get(i2).f68414b;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.MyAlertDialogTheme);
            builder.setTitle(context.getString(R.string.select_qualities));
            builder.setCancelable(true);
            builder.setItems(charSequenceArr, new DialogInterface.OnClickListener() { // from class: t8.b0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    u.u(context, str2, ((k1.a) arrayList.get(i10)).f68415c, str);
                }
            });
            builder.show();
        }

        @Override // i1.b.a
        public final void onError() {
            Context context = this.f78997a;
            String str = this.f79000d;
            if (str == null || str.isEmpty()) {
                t8.d.g(context);
            } else {
                u.u(context, this.f78998b, str, this.f78999c);
            }
        }
    }

    public class f implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f79006a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f79007b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f79008c;

        public f(Context context, String str, String str2) {
            this.f79006a = context;
            this.f79007b = str;
            this.f79008c = str2;
        }

        @Override // i1.b.a
        public final void a(ArrayList<k1.a> arrayList, boolean z2) {
            String str = this.f79008c;
            String str2 = this.f79007b;
            Context context = this.f79006a;
            if (!z2) {
                u.u(context, str2, arrayList.get(0).f68415c, str);
                return;
            }
            if (arrayList == null) {
                Toast.makeText(context, "NULL", 0).show();
                return;
            }
            CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                charSequenceArr[i2] = arrayList.get(i2).f68414b;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.MyAlertDialogTheme);
            builder.setTitle(context.getString(R.string.select_qualities));
            builder.setCancelable(true);
            builder.setItems(charSequenceArr, new o8.a(context, str2, arrayList, str, 2));
            builder.show();
        }

        @Override // i1.b.a
        public final void onError() {
            Toast.makeText(this.f79006a, "Error", 0).show();
        }
    }

    public class h extends AdListener {

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Activity f79013c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ i3 f79014d;
        public final /* synthetic */ l7 f;

        /* renamed from: g, reason: collision with root package name */
        public final /* synthetic */ e2 f79015g;
        public final /* synthetic */ c4 h;

        public h(Activity activity, i3 i3Var, l7 l7Var, e2 e2Var, c4 c4Var) {
            this.f79013c = activity;
            this.f79014d = i3Var;
            this.f = l7Var;
            this.f79015g = e2Var;
            this.h = c4Var;
        }

        @Override // com.google.android.gms.ads.AdListener
        public final void onAdFailedToLoad(@NotNull LoadAdError loadAdError) {
            Activity activity = this.f79013c;
            if (activity instanceof MovieDetailsActivity) {
                this.f79014d.f75053v.setVisibility(8);
                return;
            }
            if (activity instanceof SerieDetailsActivity) {
                this.f.f75168s.setVisibility(8);
            } else if (activity instanceof AnimeDetailsActivity) {
                this.f79015g.f74846q.setVisibility(8);
            } else if (activity instanceof StreamingetailsActivity) {
                this.h.n.setVisibility(8);
            }
        }
    }

    public class i implements PlayAdCallback {
        public final void onAdEnd(String str, boolean z2, boolean z3) {
        }

        public final void onAdEnd(String str) {
        }

        public final void creativeId(String str) {
        }

        public final void onAdClick(String str) {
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
    }

    static {
        SC.a("UmVndWxhciBMaWNlbnNl=");
        f78991l = new PagedList.Config.Builder().setEnablePlaceholders(false).setPageSize(12).setPrefetchDistance(12).setInitialLoadSizeHint(12).build();
        f78992m = null;
        StringBuilder sb2 = new StringBuilder();
        n = sb2;
        f78993o = new Formatter(sb2, Locale.getDefault());
    }

    public static void A(Activity activity, FrameLayout frameLayout, String str) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        float f2 = displayMetrics.density;
        float width = frameLayout.getWidth();
        if (width == 0.0f) {
            width = displayMetrics.widthPixels;
        }
        AdSize currentOrientationAnchoredAdaptiveBannerAdSize = AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(activity, (int) (width / f2));
        AdView adView = new AdView(activity);
        adView.setAdUnitId(str);
        frameLayout.removeAllViews();
        frameLayout.addView(adView);
        adView.setAdSize(currentOrientationAnchoredAdaptiveBannerAdSize);
        adView.loadAd(new AdRequest.Builder().build());
    }

    public static void B(Activity activity, int i2, int i10, String str) {
        int i11 = f78987d + 1;
        f78987d = i11;
        if (i2 != 1 || i10 > i11) {
            return;
        }
        InterstitialAd.load(activity.getBaseContext(), str, new AdRequest.Builder().build(), new c(activity));
    }

    public static void C(Activity activity, int i2, int i10, h7.e eVar) {
        int i11 = f78989i + 1;
        f78989i = i11;
        if (i2 != 1 || i10 > i11) {
            return;
        }
        LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(eVar.b().V0());
        levelPlayInterstitialAd.setListener(new a(levelPlayInterstitialAd, activity));
        levelPlayInterstitialAd.loadAd();
    }

    public static void D(Context context, String str, ImageView imageView) {
        ((t8.g) ((t8.h) com.bumptech.glide.c.f(context)).q().U(str)).a0().e0(R.drawable.media_placeholder).X(f0.j.f64757a).h0(m0.g.c()).N(imageView);
    }

    public static void E(Context context, String str, ImageView imageView) {
        ((t8.g) ((t8.h) com.bumptech.glide.c.f(context)).j().U(str)).a0().e0(R.drawable.media_placeholder).Y().X(f0.j.f64757a).b0(new a0(imageView, str)).N(imageView);
    }

    public static void F(Context context, String str, ImageView imageView) {
        ((t8.g) ((t8.h) com.bumptech.glide.c.f(context)).q().U(str)).a0().e0(R.drawable.media_placeholder).X(f0.j.f64757a).h0(m0.g.c()).N(imageView);
    }

    public static void G(Context context, String str, ImageView imageView) {
        ((t8.h) com.bumptech.glide.c.f(context)).s(str).a0().e0(R.drawable.placehoder_episodes).X(f0.j.f64757a).N(imageView);
    }

    public static void H(h7.e eVar, Activity activity, MaxInterstitialAd maxInterstitialAd) {
        L(activity.getApplicationContext(), eVar.b().n2(), eVar.b().p2(), eVar.b().o2());
        B(activity, eVar.b().e(), eVar.b().f(), eVar.b().o());
        if (eVar.b().N() == 1) {
            Appodeal.show(activity, 3);
        }
        C(activity, eVar.b().U0(), eVar.b().W0(), eVar);
        int d22 = eVar.b().d2();
        int g2 = eVar.b().g2();
        int i2 = h + 1;
        h = i2;
        if (d22 == 1 && g2 <= i2) {
            Vungle.loadAd(eVar.b().e2(), new v(eVar));
        }
        if (eVar.b().D() != null && !eVar.b().D().isEmpty() && maxInterstitialAd != null) {
            int B = eVar.b().B();
            int C = eVar.b().C();
            boolean isReady = maxInterstitialAd.isReady();
            int i10 = f78988g + 1;
            f78988g = i10;
            if (B == 1 && C <= i10 && isReady) {
                maxInterstitialAd.showAd();
                maxInterstitialAd.setListener(new io.sentry.config.b());
            }
        }
        if (eVar.b().T1() == 1) {
            UnityAds.load(eVar.b().P1(), new m(activity, eVar));
        }
        if (eVar.b().c() != 1 || eVar.b().l() == null) {
            return;
        }
        int c2 = eVar.b().c();
        int D0 = eVar.b().D0();
        String l4 = eVar.b().l();
        int i11 = f + 1;
        f = i11;
        if (c2 == 1 && D0 == i11) {
            com.facebook.ads.InterstitialAd interstitialAd = new com.facebook.ads.InterstitialAd(activity, l4);
            interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new y(interstitialAd)).build());
            f = 0;
        }
    }

    public static void I(TextView textView, String str) {
        if (str == null || str.trim().isEmpty()) {
            textView.setText("");
            return;
        }
        try {
            textView.setText(new SimpleDateFormat("yyyy").format(new SimpleDateFormat("yyyy-MM-dd").parse(str)));
        } catch (ParseException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static void J(Activity activity, int i2, int i10, h7.e eVar) {
        int i11 = e + 1;
        e = i11;
        if (i2 != 1 || i10 > i11) {
            return;
        }
        UnityAds.show(activity, eVar.b().P1(), new b());
    }

    public static void K(Activity activity, FrameLayout frameLayout, String str) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        float f2 = displayMetrics.density;
        float width = frameLayout.getWidth();
        if (width == 0.0f) {
            width = displayMetrics.widthPixels;
        }
        com.wortise.res.AdSize anchoredAdaptiveBannerAdSize = com.wortise.res.AdSize.getAnchoredAdaptiveBannerAdSize(activity, (int) (width / f2));
        BannerAd bannerAd = new BannerAd(activity);
        bannerAd.setAdSize(anchoredAdaptiveBannerAdSize);
        bannerAd.setAdUnitId(str);
        frameLayout.addView(bannerAd);
        bannerAd.loadAd();
    }

    public static void L(Context context, int i2, String str, int i10) {
        int i11 = f78986c + 1;
        f78986c = i11;
        if (i2 != 1 || i10 > i11) {
            return;
        }
        com.wortise.res.interstitial.InterstitialAd interstitialAd = new com.wortise.res.interstitial.InterstitialAd(context, str);
        interstitialAd.loadAd();
        interstitialAd.setListener(new w(interstitialAd));
    }

    public static void M(Context context, Bitmap bitmap, @NotNull Media media, String str, String str2, h7.e eVar, String str3, LatestEpisodes latestEpisodes) {
        int e2 = eVar.b().k1() == 1 ? e() : 0;
        Uri defaultUri = RingtoneManager.getDefaultUri(2);
        Intent intent = "0".equals(str3) ? new Intent(context.getApplicationContext(), (Class<?>) MovieDetailsActivity.class) : "1".equals(str3) ? new Intent(context.getApplicationContext(), (Class<?>) SerieDetailsActivity.class) : "2".equals(str3) ? new Intent(context.getApplicationContext(), (Class<?>) AnimeDetailsActivity.class) : ExifInterface.GPS_MEASUREMENT_3D.equals(str3) ? new Intent(context.getApplicationContext(), (Class<?>) StreamingetailsActivity.class) : "episode".equals(str3) ? new Intent(context.getApplicationContext(), (Class<?>) EpisodeDetailsActivity.class) : "episode_anime".equals(str3) ? new Intent(context.getApplicationContext(), (Class<?>) EpisodeDetailsActivity.class) : null;
        if ("0".equals(str3)) {
            intent.putExtra("movie", media);
        } else if ("1".equals(str3)) {
            intent.putExtra("movie", media);
        } else if ("2".equals(str3)) {
            intent.putExtra("movie", media);
        } else if (ExifInterface.GPS_MEASUREMENT_3D.equals(str3)) {
            intent.putExtra("movie", media);
        } else if ("episode".equals(str3)) {
            intent.putExtra("movie", latestEpisodes);
        }
        TaskStackBuilder create = TaskStackBuilder.create(context.getApplicationContext());
        create.addNextIntentWithParentStack(intent);
        int i2 = Build.VERSION.SDK_INT;
        NotificationCompat.Builder contentIntent = new NotificationCompat.Builder(context.getApplicationContext(), "CHANNEL_ID").setSmallIcon(R.drawable.notification_smal_size).setContentTitle(str).setContentText(str2).setAutoCancel(true).setSound(defaultUri).setStyle(new NotificationCompat.BigPictureStyle().bigPicture(bitmap)).setContentIntent(create.getPendingIntent(0, i2 >= 31 ? 33554432 : 134217728));
        if (i2 >= 26) {
            androidx.browser.trusted.e.w();
            ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(androidx.browser.trusted.e.c(eVar.b().v()));
        }
        ((NotificationManager) context.getApplicationContext().getSystemService("notification")).notify(e2, contentIntent.build());
    }

    public static void N(Context context, h7.e eVar) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
        intent.putExtra("android.intent.extra.TEXT", "Hey, have you tried MovieBlast? It's an app that lets you Watch or Download Latest Movies, Web Series for free! Download it from " + eVar.b().y());
        context.startActivity(Intent.createChooser(intent, "Share link using"));
    }

    public static void O(h7.e eVar, final Activity activity, final i3 i3Var, final l7 l7Var, final e2 e2Var, final c4 c4Var, s5.u uVar) {
        if (eVar.b().l2() == 1) {
            if (activity instanceof MovieDetailsActivity) {
                K(activity, i3Var.f75041g, eVar.b().m2());
            } else if (activity instanceof BaseActivity) {
                K(activity, uVar.f75490m, eVar.b().m2());
            } else if (activity instanceof SerieDetailsActivity) {
                K(activity, l7Var.f, eVar.b().m2());
            } else if (activity instanceof AnimeDetailsActivity) {
                K(activity, e2Var.f, eVar.b().m2());
            } else if (activity instanceof StreamingetailsActivity) {
                K(activity, c4Var.f74774d, eVar.b().m2());
            }
        }
        if (eVar.b().j() != null && eVar.b().a() == 1) {
            if (activity instanceof BaseActivity) {
                A(activity, uVar.f75484c, eVar.b().j());
            } else if (activity instanceof MovieDetailsActivity) {
                A(activity, i3Var.f75041g, eVar.b().j());
            } else if (activity instanceof SerieDetailsActivity) {
                A(activity, l7Var.f, eVar.b().j());
            } else if (activity instanceof AnimeDetailsActivity) {
                A(activity, e2Var.f, eVar.b().j());
            } else if (activity instanceof StreamingetailsActivity) {
                A(activity, c4Var.f74774d, eVar.b().j());
            }
        }
        if (eVar.b().M() == 1) {
            Appodeal.setBannerViewId(R.id.appodealBannerView);
            Appodeal.show(activity, 64);
        }
        if (eVar.b().S1() == 1) {
            BannerView bannerView = new BannerView(activity, eVar.b().N1(), new UnityBannerSize(320, 50));
            bannerView.setListener(new g(activity, uVar, i3Var, l7Var, e2Var, c4Var));
            if (activity instanceof BaseActivity) {
                uVar.f75489l.addView(bannerView);
            } else if (activity instanceof MovieDetailsActivity) {
                i3Var.X.addView(bannerView);
            } else if (activity instanceof SerieDetailsActivity) {
                l7Var.Y.addView(bannerView);
            } else if (activity instanceof AnimeDetailsActivity) {
                e2Var.W.addView(bannerView);
            } else if (activity instanceof StreamingetailsActivity) {
                c4Var.B.addView(bannerView);
            }
            bannerView.load();
        }
        if (eVar.b().q() == 1) {
            AdLoader.Builder builder = new AdLoader.Builder(activity, eVar.b().p());
            builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() { // from class: t8.s
                @Override // com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener
                public final void onNativeAdLoaded(NativeAd nativeAd) {
                    Activity activity2 = activity;
                    if (activity2.isDestroyed() || activity2.isFinishing() || activity2.isChangingConfigurations()) {
                        nativeAd.destroy();
                        return;
                    }
                    NativeAdView nativeAdView = (NativeAdView) activity2.getLayoutInflater().inflate(R.layout.ad_unified, (ViewGroup) null);
                    nativeAdView.setMediaView((MediaView) nativeAdView.findViewById(R.id.ad_media));
                    nativeAdView.setHeadlineView(nativeAdView.findViewById(R.id.ad_headline));
                    nativeAdView.setBodyView(nativeAdView.findViewById(R.id.ad_body));
                    nativeAdView.setCallToActionView(nativeAdView.findViewById(R.id.ad_call_to_action));
                    nativeAdView.setIconView(nativeAdView.findViewById(R.id.ad_app_icon));
                    nativeAdView.setPriceView(nativeAdView.findViewById(R.id.ad_price));
                    nativeAdView.setStarRatingView(nativeAdView.findViewById(R.id.ad_stars));
                    nativeAdView.setStoreView(nativeAdView.findViewById(R.id.ad_store));
                    nativeAdView.setAdvertiserView(nativeAdView.findViewById(R.id.ad_advertiser));
                    View headlineView = nativeAdView.getHeadlineView();
                    Objects.requireNonNull(headlineView);
                    ((TextView) headlineView).setText(nativeAd.getHeadline());
                    MediaView mediaView = nativeAdView.getMediaView();
                    Objects.requireNonNull(mediaView);
                    MediaContent mediaContent = nativeAd.getMediaContent();
                    Objects.requireNonNull(mediaContent);
                    mediaView.setMediaContent(mediaContent);
                    if (nativeAd.getBody() == null) {
                        View bodyView = nativeAdView.getBodyView();
                        Objects.requireNonNull(bodyView);
                        bodyView.setVisibility(4);
                    } else {
                        View bodyView2 = nativeAdView.getBodyView();
                        Objects.requireNonNull(bodyView2);
                        bodyView2.setVisibility(0);
                        ((TextView) nativeAdView.getBodyView()).setText(nativeAd.getBody());
                    }
                    if (nativeAd.getCallToAction() == null) {
                        View callToActionView = nativeAdView.getCallToActionView();
                        Objects.requireNonNull(callToActionView);
                        callToActionView.setVisibility(4);
                    } else {
                        View callToActionView2 = nativeAdView.getCallToActionView();
                        Objects.requireNonNull(callToActionView2);
                        callToActionView2.setVisibility(0);
                        ((Button) nativeAdView.getCallToActionView()).setText(nativeAd.getCallToAction());
                    }
                    if (nativeAd.getIcon() == null) {
                        View iconView = nativeAdView.getIconView();
                        Objects.requireNonNull(iconView);
                        iconView.setVisibility(8);
                    } else {
                        View iconView2 = nativeAdView.getIconView();
                        Objects.requireNonNull(iconView2);
                        ((ImageView) iconView2).setImageDrawable(nativeAd.getIcon().getDrawable());
                        nativeAdView.getIconView().setVisibility(0);
                    }
                    if (nativeAd.getPrice() == null) {
                        View priceView = nativeAdView.getPriceView();
                        Objects.requireNonNull(priceView);
                        priceView.setVisibility(4);
                    } else {
                        View priceView2 = nativeAdView.getPriceView();
                        Objects.requireNonNull(priceView2);
                        priceView2.setVisibility(0);
                        ((TextView) nativeAdView.getPriceView()).setText(nativeAd.getPrice());
                    }
                    if (nativeAd.getStore() == null) {
                        View storeView = nativeAdView.getStoreView();
                        Objects.requireNonNull(storeView);
                        storeView.setVisibility(4);
                    } else {
                        View storeView2 = nativeAdView.getStoreView();
                        Objects.requireNonNull(storeView2);
                        storeView2.setVisibility(0);
                        ((TextView) nativeAdView.getStoreView()).setText(nativeAd.getStore());
                    }
                    if (nativeAd.getStarRating() == null) {
                        View starRatingView = nativeAdView.getStarRatingView();
                        Objects.requireNonNull(starRatingView);
                        starRatingView.setVisibility(4);
                    } else {
                        View starRatingView2 = nativeAdView.getStarRatingView();
                        Objects.requireNonNull(starRatingView2);
                        ((RatingBar) starRatingView2).setRating(nativeAd.getStarRating().floatValue());
                        nativeAdView.getStarRatingView().setVisibility(0);
                    }
                    if (nativeAd.getAdvertiser() == null) {
                        View advertiserView = nativeAdView.getAdvertiserView();
                        Objects.requireNonNull(advertiserView);
                        advertiserView.setVisibility(4);
                    } else {
                        View advertiserView2 = nativeAdView.getAdvertiserView();
                        Objects.requireNonNull(advertiserView2);
                        ((TextView) advertiserView2).setText(nativeAd.getAdvertiser());
                        nativeAdView.getAdvertiserView().setVisibility(0);
                    }
                    nativeAdView.setNativeAd(nativeAd);
                    if (activity2 instanceof MovieDetailsActivity) {
                        i3 i3Var2 = i3Var;
                        i3Var2.f75053v.removeAllViews();
                        i3Var2.f75053v.addView(nativeAdView);
                        return;
                    }
                    if (activity2 instanceof SerieDetailsActivity) {
                        l7 l7Var2 = l7Var;
                        l7Var2.f75168s.removeAllViews();
                        l7Var2.f75168s.addView(nativeAdView);
                    } else if (activity2 instanceof AnimeDetailsActivity) {
                        e2 e2Var2 = e2Var;
                        e2Var2.f74846q.removeAllViews();
                        e2Var2.f74846q.addView(nativeAdView);
                    } else if (activity2 instanceof StreamingetailsActivity) {
                        c4 c4Var2 = c4Var;
                        c4Var2.n.removeAllViews();
                        c4Var2.n.addView(nativeAdView);
                    }
                }
            });
            builder.withNativeAdOptions(new NativeAdOptions.Builder().setVideoOptions(new VideoOptions.Builder().build()).build());
            builder.withAdListener(new h(activity, i3Var, l7Var, e2Var, c4Var)).build().loadAd(new AdRequest.Builder().build());
        }
        if (eVar.b().S0() == 1) {
            k = new LevelPlayBannerAdView(activity, eVar.b().T0(), new LevelPlayBannerAdView.Config.Builder().setAdSize(LevelPlayAdSize.createAdaptiveAdSize(activity)).build());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            if (activity instanceof BaseActivity) {
                uVar.f75486g.addView(k, 0, layoutParams);
            } else if (activity instanceof MovieDetailsActivity) {
                i3Var.f75044l.addView(k, 0, layoutParams);
            } else if (activity instanceof SerieDetailsActivity) {
                l7Var.k.addView(k, 0, layoutParams);
            } else if (activity instanceof AnimeDetailsActivity) {
                e2Var.k.addView(k, 0, layoutParams);
            } else if (activity instanceof StreamingetailsActivity) {
                c4Var.f74776i.addView(k, 0, layoutParams);
            }
            k.loadAd();
        }
        if (eVar.b().b2() == 1) {
            BannerAdConfig bannerAdConfig = new BannerAdConfig();
            bannerAdConfig.setAdSize(AdConfig.AdSize.BANNER);
            if (Banners.canPlayAd(eVar.b().c2(), bannerAdConfig.getAdSize())) {
                View banner = Banners.getBanner(eVar.b().c2(), bannerAdConfig, new i());
                if (activity instanceof BaseActivity) {
                    uVar.f75483b.addView(banner);
                } else if (activity instanceof MovieDetailsActivity) {
                    i3Var.f.addView(banner);
                } else if (activity instanceof SerieDetailsActivity) {
                    l7Var.f75157d.addView(banner);
                } else if (activity instanceof AnimeDetailsActivity) {
                    e2Var.f74838d.addView(banner);
                } else if (activity instanceof StreamingetailsActivity) {
                    c4Var.f74773c.addView(banner);
                }
            }
        }
        if (eVar.b().z() == 1) {
            MaxAdView maxAdView = new MaxAdView(eVar.b().A(), activity);
            if (activity instanceof BaseActivity) {
                uVar.f75488j.addView(maxAdView);
            } else if (activity instanceof MovieDetailsActivity) {
                i3Var.B.addView(maxAdView);
            } else if (activity instanceof SerieDetailsActivity) {
                l7Var.f75174y.addView(maxAdView);
            } else if (activity instanceof AnimeDetailsActivity) {
                e2Var.f74852w.addView(maxAdView);
            } else if (activity instanceof StreamingetailsActivity) {
                c4Var.f74782q.addView(maxAdView);
            }
            maxAdView.loadAd();
            maxAdView.setListener(new j());
            maxAdView.setRevenueListener(new m4.b());
        }
        if (eVar.b().H() == 1 && eVar.b().E() != null) {
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(eVar.b().E(), activity);
            maxNativeAdLoader.setNativeAdListener(new k(maxNativeAdLoader, activity, i3Var, l7Var, e2Var, c4Var));
            maxNativeAdLoader.loadAd();
        }
        if (eVar.b().b() == 1) {
            l lVar = new l();
            com.facebook.ads.AdView adView = new com.facebook.ads.AdView(activity, eVar.b().k(), com.facebook.ads.AdSize.BANNER_HEIGHT_50);
            if (activity instanceof MovieDetailsActivity) {
                i3Var.k.addView(adView);
            } else if (activity instanceof SerieDetailsActivity) {
                l7Var.f75161j.addView(adView);
            } else if (activity instanceof AnimeDetailsActivity) {
                e2Var.f74841j.addView(adView);
            } else if (activity instanceof StreamingetailsActivity) {
                c4Var.h.addView(adView);
            }
            adView.loadAd(adView.buildLoadAdConfig().withAdListener(lVar).build());
            return;
        }
        if (activity instanceof MovieDetailsActivity) {
            i3Var.k.setVisibility(8);
            return;
        }
        if (activity instanceof SerieDetailsActivity) {
            l7Var.f75161j.setVisibility(8);
        } else if (activity instanceof AnimeDetailsActivity) {
            e2Var.f74841j.setVisibility(8);
        } else if (activity instanceof StreamingetailsActivity) {
            c4Var.h.setVisibility(8);
        }
    }

    public static void P(Context context, String str, h7.e eVar, boolean z2) {
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(eVar.b().v() + (z2 ? " Signature" : " Hash"), str));
        Toast.makeText(context, "Signature copied to clipboard", 0).show();
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public static void Q(Activity activity) {
        Window window = activity.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
    }

    public static void R(FragmentActivity fragmentActivity, Media media, String str, o5.a aVar) {
        if (aVar.f() != null && !aVar.f().isEmpty()) {
            t8.c.f78949o = aVar.f();
        }
        if (aVar.n() != null && !aVar.n().isEmpty()) {
            t8.c.f78950p = aVar.n();
        }
        String U = media.U();
        String name = media.getName();
        String c2 = aVar.c() == null ? "" : aVar.c();
        int g2 = aVar.g();
        String b10 = aVar.b();
        Intent intent = new Intent(fragmentActivity, (Class<?>) EasyPlexMainPlayer.class);
        intent.putExtra("easyplex_media_key", k5.a.c(media.getId(), null, null, "streaming", name, str, U, null, null, null, null, null, null, null, null, null, null, g2, null, null, 0, 0, null, null, 0.0f, c2, b10, aVar.a()));
        intent.putExtra("movie", media);
        fragmentActivity.startActivity(intent);
    }

    public static void S(Context context, Media media, String str, int i2, o5.a aVar) {
        String U = media.U();
        String name = media.getName();
        Intent intent = new Intent(context, (Class<?>) EasyPlexMainPlayer.class);
        intent.putExtra("easyplex_media_key", k5.a.c(media.getId(), null, null, "streaming", name, str, U, null, null, null, null, null, null, null, null, null, Integer.valueOf(media.V()), i2, null, null, 0, 0, null, null, 0.0f, aVar.c(), aVar.b(), aVar.a()));
        intent.putExtra("movie", media);
        context.startActivity(intent);
    }

    public static void T(@NonNull Context context, String str, String str2, String str3, h7.e eVar, String str4) {
        if (str == null || str.isEmpty()) {
            if (str4 == null || str4.isEmpty()) {
                t8.d.g(context);
                return;
            } else {
                u(context, str2, str4, str3);
                return;
            }
        }
        if (!str.contains("youtube")) {
            str = "https://www.youtube.com/watch?v=".concat(str);
        }
        if (eVar.b().c0() != null && eVar.b().c0().equals("All")) {
            i1.b bVar = new i1.b(context);
            if (eVar.b().N0() != null && !m4.b.b(eVar)) {
                i1.b.e = eVar.b().N0();
            }
            i1.b.f66269d = t8.c.k;
            bVar.f66272b = new d(context, str2, str3, str4);
            bVar.b(str);
            return;
        }
        if (!eVar.b().c0().equals("Youtube")) {
            t8.d.g(context);
            return;
        }
        i1.b bVar2 = new i1.b(context);
        if (eVar.b().N0() != null && !m4.b.b(eVar)) {
            i1.b.e = eVar.b().N0();
        }
        i1.b.f66269d = t8.c.k;
        bVar2.f66272b = new f(context, str2, str3);
        bVar2.b(str);
    }

    public static void U(Context context, String str, h5.a aVar) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(Uri.parse(str), "video/*");
        intent.setPackage("com.mxtech.videoplayer.ad");
        intent.putExtra("title", aVar.k());
        intent.putExtra("poster", aVar.o());
        Bundle bundle = new Bundle();
        bundle.putString(Command.HTTP_HEADER_USER_AGENT, t8.c.f78950p);
        bundle.putString("Referer", t8.c.f78949o);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("headers", bundle);
        intent.putExtra("secure_uri", true);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            a7.h.n("market://details?id=com.mxtech.videoplayer.ad", intent2, context, intent2);
        }
    }

    public static void V(Context context, String str, h5.a aVar, h7.e eVar) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(Uri.parse(str), "video/*");
        intent.setPackage("com.instantbits.cast.webvideo");
        intent.putExtra("title", aVar.k());
        intent.putExtra("poster", aVar.o());
        Bundle bundle = new Bundle();
        w0.s(eVar, bundle, Command.HTTP_HEADER_USER_AGENT);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("headers", bundle);
        intent.putExtra("secure_uri", true);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            a7.h.n("market://details?id=com.instantbits.cast.webvideo", intent2, context, intent2);
        }
    }

    public static void W(Context context, String str, h5.a aVar) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(Uri.parse(str), "video/*");
        intent.setPackage("org.videolan.vlc");
        intent.putExtra("title", aVar.k());
        intent.putExtra("poster", aVar.o());
        Bundle bundle = new Bundle();
        bundle.putString(Command.HTTP_HEADER_USER_AGENT, t8.c.f78950p);
        bundle.putString("Referer", t8.c.f78949o);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("headers", bundle);
        intent.putExtra("secure_uri", true);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            a7.h.n("market://details?id=org.videolan.vlc", intent2, context, intent2);
        }
    }

    public static void X(Context context, String str, LatestEpisodes latestEpisodes) {
        String str2 = "S0" + latestEpisodes.N() + ExifInterface.LONGITUDE_EAST + latestEpisodes.B() + " : " + latestEpisodes.A();
        Intent intent = new Intent("android.intent.action.VIEW");
        m0.p(str, intent, "video/*", "com.mxtech.videoplayer.ad");
        intent.putExtra("title", str2);
        intent.putExtra("poster", latestEpisodes.S());
        Bundle bundle = new Bundle();
        bundle.putString(Command.HTTP_HEADER_USER_AGENT, t8.c.f78950p);
        bundle.putString("Referer", t8.c.f78949o);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("headers", bundle);
        intent.putExtra("secure_uri", true);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            a7.h.n("market://details?id=com.mxtech.videoplayer.ad", intent2, context, intent2);
        }
    }

    public static void Y(Context context, String str, LatestEpisodes latestEpisodes) {
        String str2 = "S0" + latestEpisodes.N() + ExifInterface.LONGITUDE_EAST + latestEpisodes.B() + " : " + latestEpisodes.A();
        Intent intent = new Intent("android.intent.action.VIEW");
        m0.p(str, intent, "video/*", "com.instantbits.cast.webvideo");
        intent.putExtra("title", str2);
        intent.putExtra("poster", latestEpisodes.S());
        Bundle bundle = new Bundle();
        bundle.putString(Command.HTTP_HEADER_USER_AGENT, t8.c.f78950p);
        bundle.putString("Referer", t8.c.f78949o);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("headers", bundle);
        intent.putExtra("secure_uri", true);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            a7.h.n("market://details?id=com.instantbits.cast.webvideo", intent2, context, intent2);
        }
    }

    public static void Z(Context context, String str, LatestEpisodes latestEpisodes) {
        String str2 = "S0" + latestEpisodes.N() + ExifInterface.LONGITUDE_EAST + latestEpisodes.B() + " : " + latestEpisodes.A();
        Intent intent = new Intent("android.intent.action.VIEW");
        m0.p(str, intent, "video/*", "org.videolan.vlc");
        intent.putExtra("title", str2);
        intent.putExtra("poster", latestEpisodes.S());
        Bundle bundle = new Bundle();
        bundle.putString(Command.HTTP_HEADER_USER_AGENT, t8.c.f78950p);
        bundle.putString("Referer", t8.c.f78949o);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("headers", bundle);
        intent.putExtra("secure_uri", true);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            a7.h.n("market://details?id=org.videolan.vlc", intent2, context, intent2);
        }
    }

    public static void a(Context context, String str) {
        if (Build.VERSION.SDK_INT != 25) {
            Toast.makeText(context, str, 0).show();
            return;
        }
        rr.c a10 = rr.c.a(context, str);
        a10.b(new android.support.v4.media.session.i(27));
        a10.show();
    }

    public static void a0(Context context, String str, Media media) {
        if (media.p0() == null || media.p0().isEmpty()) {
            f78990j = media.getName();
        } else {
            f78990j = media.p0();
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        m0.p(str, intent, "video/*", "com.mxtech.videoplayer.ad");
        intent.putExtra("title", f78990j);
        intent.putExtra("poster", media.q());
        Bundle bundle = new Bundle();
        bundle.putString(Command.HTTP_HEADER_USER_AGENT, t8.c.f78950p);
        bundle.putString("Referer", t8.c.f78949o);
        bundle.putString("Referer", t8.c.f78949o);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("headers", bundle);
        intent.putExtra("Referer", t8.c.f78949o);
        intent.putExtra("secure_uri", true);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            a7.h.n("market://details?id=com.mxtech.videoplayer.ad", intent2, context, intent2);
        }
    }

    public static String b(long j10) {
        return j10 < 0 ? "" : j10 < 1024 ? String.format(Locale.getDefault(), "%.1fB", Double.valueOf(j10)) : j10 < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED ? String.format(Locale.getDefault(), "%.1fKB", Double.valueOf(j10 / 1024.0d)) : j10 < 1073741824 ? String.format(Locale.getDefault(), "%.1fMB", Double.valueOf(j10 / 1048576.0d)) : String.format(Locale.getDefault(), "%.1fGB", Double.valueOf(j10 / 1.073741824E9d));
    }

    public static void b0(Context context, String str, Media media) {
        if (media.p0() == null || media.p0().isEmpty()) {
            f78990j = media.getName();
        } else {
            f78990j = media.p0();
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        m0.p(str, intent, "video/*", "com.instantbits.cast.webvideo");
        intent.putExtra("title", f78990j);
        intent.putExtra("poster", media.q());
        Bundle bundle = new Bundle();
        bundle.putString(Command.HTTP_HEADER_USER_AGENT, t8.c.f78950p);
        bundle.putString("Referer", t8.c.f78949o);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("headers", bundle);
        intent.putExtra("secure_uri", true);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            a7.h.n("market://details?id=com.instantbits.cast.webvideo", intent2, context, intent2);
        }
    }

    public static boolean c(Context context) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) {
            return false;
        }
        return networkCapabilities.hasCapability(12);
    }

    public static void c0(Context context, String str, Media media) {
        if (media.p0() == null || media.p0().isEmpty()) {
            f78990j = media.getName();
        } else {
            f78990j = media.p0();
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        m0.p(str, intent, "video/*", "com.instantbits.cast.webvideo");
        intent.putExtra("title", f78990j);
        intent.putExtra("poster", media.q());
        Bundle bundle = new Bundle();
        bundle.putString(Command.HTTP_HEADER_USER_AGENT, t8.c.f78950p);
        bundle.putString("Referer", t8.c.f78949o);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("headers", bundle);
        intent.putExtra("secure_uri", true);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            a7.h.n("market://details?id=com.instantbits.cast.webvideo", intent2, context, intent2);
        }
    }

    public static Uri d(Context context, Uri uri) {
        InputStreamReader inputStreamReader;
        try {
            com.ibm.icu.text.e eVar = new com.ibm.icu.text.e();
            int i2 = 8000;
            eVar.f44724a = new byte[8000];
            eVar.f44726c = new short[256];
            boolean z2 = false;
            eVar.f44727d = false;
            BufferedInputStream bufferedInputStream = new BufferedInputStream(context.getContentResolver().openInputStream(uri));
            eVar.f44728g = bufferedInputStream;
            bufferedInputStream.mark(8000);
            eVar.e = new byte[8000];
            eVar.f = 0;
            while (i2 > 0) {
                int read = eVar.f44728g.read(eVar.e, eVar.f, i2);
                if (read <= 0) {
                    break;
                }
                eVar.f += read;
                i2 -= read;
            }
            eVar.f44728g.reset();
            com.ibm.icu.text.f a10 = eVar.a();
            if (StandardCharsets.UTF_8.displayName().equals(a10.f44734g)) {
                return uri;
            }
            String path = uri.getPath();
            File file = new File(context.getCacheDir(), path.substring(path.lastIndexOf(DomExceptionUtils.SEPARATOR) + 1));
            InputStream inputStream = a10.f;
            if (inputStream == null) {
                inputStream = new ByteArrayInputStream(a10.f44732c, 0, a10.f44733d);
            }
            try {
                inputStream.reset();
                inputStreamReader = new InputStreamReader(inputStream, a10.f44734g);
            } catch (IOException unused) {
                inputStreamReader = null;
            }
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            char[] cArr = new char[512];
            int i10 = 0;
            while (true) {
                int read2 = bufferedReader.read(cArr);
                if (read2 == -1) {
                    z2 = true;
                    break;
                }
                bufferedWriter.write(cArr, 0, read2);
                i10++;
                if (i10 * 512 > 2000000) {
                    break;
                }
            }
            bufferedWriter.close();
            bufferedReader.close();
            if (z2) {
                return Uri.fromFile(file);
            }
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return uri;
        }
    }

    public static void d0(Context context, String str, Media media, o5.a aVar) {
        if (media.p0() == null || media.p0().isEmpty()) {
            f78990j = media.getName();
        } else {
            f78990j = media.p0();
        }
        if (aVar != null && aVar.f() != null && !aVar.f().isEmpty()) {
            t8.c.f78949o = aVar.f();
        }
        if (aVar != null && aVar.n() != null && !aVar.n().isEmpty()) {
            t8.c.f78950p = aVar.n();
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        m0.p(str, intent, "video/*", "org.videolan.vlc");
        intent.putExtra("title", f78990j);
        intent.putExtra("poster", media.q());
        Bundle bundle = new Bundle();
        bundle.putString(Command.HTTP_HEADER_USER_AGENT, t8.c.f78950p);
        bundle.putString("Referer", t8.c.f78949o);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("Referer", t8.c.f78949o);
        intent.putExtra("headers", bundle);
        intent.putExtra("secure_uri", true);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            a7.h.n("market://details?id=org.videolan.vlc", intent2, context, intent2);
        }
    }

    public static int e() {
        char[] charArray = "1234567890".toCharArray();
        StringBuilder sb2 = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        for (int i2 = 0; i2 < 2; i2++) {
            sb2.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        return Integer.parseInt(sb2.toString());
    }

    public static void f(Context context, String str, Media media, h7.e eVar, h5.a aVar, boolean z2) {
        if (z2) {
            f78990j = aVar.k();
        } else if (media.p0() == null || media.p0().isEmpty()) {
            f78990j = media.getName();
        } else {
            f78990j = media.p0();
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        m0.p(str, intent, "video/*", "idm.internet.download.manager");
        intent.putExtra("title", f78990j);
        Bundle bundle = new Bundle();
        w0.s(eVar, bundle, Command.HTTP_HEADER_USER_AGENT);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("headers", bundle);
        intent.putExtra("secure_uri", true);
        try {
            try {
                context.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=idm.internet.download.manager")));
            }
        } catch (ActivityNotFoundException unused2) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=idm.internet.download.manager")));
        }
    }

    public static void g(Context context, String str, Media media, h7.e eVar, h5.a aVar, boolean z2) {
        if (z2) {
            f78990j = aVar.k();
        } else if (media.p0() == null || media.p0().isEmpty()) {
            f78990j = media.getName();
        } else {
            f78990j = media.p0();
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        m0.p(str, intent, "video/*", "com.dv.adm");
        intent.putExtra("title", f78990j);
        Bundle bundle = new Bundle();
        w0.s(eVar, bundle, Command.HTTP_HEADER_USER_AGENT);
        intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
        intent.putExtra("headers", bundle);
        intent.putExtra("secure_uri", true);
        try {
            try {
                context.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.dv.adm")));
            }
        } catch (ActivityNotFoundException unused2) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.dv.adm")));
        }
    }

    public static int h(Context context, int i2) {
        return Math.round(TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics()));
    }

    public static double i(float f2, float f10, float f11, float f12, boolean z2) {
        return z2 ? Double.parseDouble(String.valueOf(((f2 + f10) + f12) / 3.0f)) : Double.parseDouble(String.valueOf((((f2 + f10) + f12) + f11) / 4.0f));
    }

    public static long j(File file) {
        long length;
        long j10 = 0;
        for (File file2 : file.listFiles()) {
            if (file2 == null || !file2.isDirectory()) {
                if (file2 != null && file2.isFile()) {
                    length = file2.length();
                }
            } else {
                length = j(file2);
            }
            j10 = length + j10;
        }
        return j10;
    }

    public static String k() {
        return new String(Base64.decode("aHR0cHM6Ly9hcGkuZW52YXRvLmNvbS92My8=".getBytes(StandardCharsets.UTF_8), 0));
    }

    public static String l(long j10, boolean z2) {
        long j11 = j10 == C.TIME_UNSET ? 0L : j10;
        long j12 = (500 + j11) / 1000;
        long j13 = j12 % 60;
        long j14 = (j12 / 60) % 60;
        long j15 = j12 / 3600;
        n.setLength(0);
        Formatter formatter = f78993o;
        String formatter2 = j15 > 0 ? formatter.format("%d:%02d:%02d", Long.valueOf(j15), Long.valueOf(j14), Long.valueOf(j13)).toString() : formatter.format("%02d:%02d", Long.valueOf(j14), Long.valueOf(j13)).toString();
        return (!z2 || j11 == 0) ? formatter2 : w0.l("-", formatter2);
    }

    public static String m(Uri uri) {
        String path = uri.getPath();
        return (path.endsWith(".ssa") || path.endsWith(".ass")) ? MimeTypes.TEXT_SSA : path.endsWith(".vtt") ? MimeTypes.TEXT_VTT : (path.endsWith(".ttml") || path.endsWith(".xml") || path.endsWith(".dfxp")) ? MimeTypes.APPLICATION_TTML : MimeTypes.APPLICATION_SUBRIP;
    }

    public static String n(Integer num) {
        char[] cArr = {' ', 'k', 'M', 'B', 'T', 'P', 'E'};
        long longValue = num.longValue();
        double d10 = longValue;
        int floor = (int) Math.floor(Math.log10(d10));
        int i2 = floor / 3;
        if (floor < 3 || i2 >= 7) {
            return new DecimalFormat("#,##0").format(longValue);
        }
        return new DecimalFormat("#0.0").format(d10 / Math.pow(10.0d, 3 * i2)) + cArr[i2];
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public static void o(@NonNull final Activity activity, final boolean z2, final int i2) {
        int i10;
        activity.getWindow().setFlags(1024, 1024);
        View decorView = activity.getWindow().getDecorView();
        if (Util.f33110a > 18) {
            i10 = 7942;
        } else {
            final Handler handler = new Handler(Looper.getMainLooper());
            decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: t8.r
                @Override // android.view.View.OnSystemUiVisibilityChangeListener
                public final void onSystemUiVisibilityChange(int i11) {
                    if (i11 == 0) {
                        ai.j jVar = new ai.j(activity, 15);
                        boolean z3 = z2;
                        Handler handler2 = handler;
                        if (z3) {
                            handler2.post(jVar);
                        } else {
                            handler2.postDelayed(jVar, i2);
                        }
                    }
                }
            });
            i10 = 1798;
        }
        decorView.setSystemUiVisibility(i10);
    }

    public static synchronized String p(Context context) {
        String str;
        synchronized (u.class) {
            try {
                if (f78992m == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("PREF_UNIQUE_ID", 0);
                    String string = sharedPreferences.getString("PREF_UNIQUE_ID", null);
                    f78992m = string;
                    if (string == null) {
                        f78992m = UUID.randomUUID().toString();
                        SharedPreferences.Editor edit = sharedPreferences.edit();
                        edit.putString("PREF_UNIQUE_ID", f78992m);
                        edit.apply();
                    }
                }
                str = f78992m;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public static boolean q(Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName().charAt(0));
        return directionality == 1 || directionality == 2;
    }

    public static void r(Context context, String str, Media media, String str2, String str3, h7.e eVar, String str4, LatestEpisodes latestEpisodes) {
        t8.g gVar = (t8.g) ((t8.h) com.bumptech.glide.c.f(context.getApplicationContext())).q().U(str);
        gVar.O(new e(new Bitmap[1], context, media, str2, str3, eVar, str4, latestEpisodes), gVar);
    }

    public static void s(ImageView imageView, Context context) {
        t8.h hVar = (t8.h) com.bumptech.glide.c.f(context);
        t8.g a02 = ((t8.g) hVar.j().S(Integer.valueOf(R.drawable.minilogo))).a0();
        o0.d dVar = new o0.d();
        dVar.f17142b = new x0.c(300);
        a02.h0(dVar).N(imageView);
    }

    public static void t(AppCompatActivity appCompatActivity, Toolbar toolbar, AppBarLayout appBarLayout) {
        appCompatActivity.setSupportActionBar(toolbar);
        toolbar.setTitleTextColor(-1);
        toolbar.setTitle((CharSequence) null);
        if (appBarLayout != null) {
            appBarLayout.bringToFront();
        }
        appCompatActivity.getSupportActionBar().setDisplayShowTitleEnabled(false);
        if (appCompatActivity.getSupportActionBar() != null) {
            appCompatActivity.getSupportActionBar().setDisplayHomeAsUpEnabled(false);
            appCompatActivity.getSupportActionBar().setHomeButtonEnabled(false);
            appCompatActivity.getSupportActionBar().setDisplayShowHomeEnabled(false);
            appCompatActivity.getSupportActionBar().setIcon((Drawable) null);
            appCompatActivity.getSupportActionBar().setLogo((Drawable) null);
        }
    }

    public static void u(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, (Class<?>) EasyPlexMainPlayer.class);
        intent.putExtra("easyplex_media_key", k5.a.c("4", null, null, "trailer", str, str2, str3, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0, 0, null, null, 0.0f, null, null, 0));
        context.startActivity(intent);
    }

    public static void v(Context context, String str, ImageView imageView) {
        RoundedBitmapDrawable create = RoundedBitmapDrawableFactory.create(context.getResources(), BitmapFactory.decodeResource(context.getResources(), R.drawable.avatar_default));
        create.setCircular(true);
        t8.g W = ((t8.g) ((t8.h) com.bumptech.glide.c.c(context).b(context)).q().U(str)).f0(create).Z(create).W();
        W.O(new z(imageView, context, imageView), W);
    }

    public static void w(int i2, Activity activity) {
        if (i2 == 1) {
            activity.getWindow().setFlags(8192, 8192);
        }
    }

    public static void x(LinearLayout linearLayout, FragmentActivity fragmentActivity, RecyclerView.Adapter adapter) {
        linearLayout.removeAllViews();
        RecyclerView recyclerView = new RecyclerView(fragmentActivity);
        recyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        recyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivity, 0, false));
        recyclerView.addItemDecoration(new o(1, h(fragmentActivity, 0)));
        recyclerView.setAdapter(adapter);
        linearLayout.addView(recyclerView);
    }

    public static void y(Context context, CardView cardView, boolean z2) {
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, context.getResources().getDimensionPixelSize(z2 ? R.dimen.cardview_disable_shadow : R.dimen.cardview_enable_shadow));
            cardView.setLayoutParams(marginLayoutParams);
        }
    }

    public static void z(FragmentActivity fragmentActivity, String str, String str2, c7.c0 c0Var, r5.m mVar) {
        Dialog dialog = new Dialog(fragmentActivity);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.dialog_movies_by_genres);
        dialog.setCancelable(false);
        WindowManager.LayoutParams g2 = j0.g(dialog.getWindow(), 0);
        k0.o(dialog, g2);
        g2.gravity = 80;
        g2.width = -1;
        g2.height = -1;
        RecyclerView recyclerView = (RecyclerView) dialog.findViewById(R.id.rv_movies_genres);
        TextView textView = (TextView) dialog.findViewById(R.id.movietitle);
        recyclerView.setLayoutManager(new GridLayoutManager(fragmentActivity, 3));
        recyclerView.addItemDecoration(new o(3, h(fragmentActivity, 0)));
        recyclerView.setAdapter(c0Var);
        textView.setText(str2);
        boolean equals = str.equals("languages");
        MutableLiveData<String> mutableLiveData = f78984a;
        if (equals) {
            mutableLiveData.setValue("languages");
            Transformations.switchMap(mutableLiveData, new b7.i(mVar, 3)).observe(fragmentActivity, new a6.o(c0Var, 5));
        } else if (str.equals(L6.E1)) {
            mutableLiveData.setValue(L6.E1);
            Transformations.switchMap(mutableLiveData, new k7.a(mVar, 3)).observe(fragmentActivity, new a6.p(c0Var, 6));
        } else {
            mutableLiveData.setValue(str);
            Transformations.switchMap(mutableLiveData, new b7.s(mVar, 2)).observe(fragmentActivity, new a6.q(c0Var, 6));
        }
        dialog.show();
        dialog.getWindow().setAttributes(g2);
        dialog.findViewById(R.id.bt_close).setOnClickListener(new n0(dialog, 7));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
    }

    public class a implements LevelPlayInterstitialAdListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LevelPlayInterstitialAd f78994a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Activity f78995b;

        public a(LevelPlayInterstitialAd levelPlayInterstitialAd, Activity activity) {
            this.f78994a = levelPlayInterstitialAd;
            this.f78995b = activity;
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final /* synthetic */ void onAdClicked(LevelPlayAdInfo levelPlayAdInfo) {
            mh.a.a(this, levelPlayAdInfo);
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final void onAdClosed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
            u.f78989i = 0;
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final void onAdDisplayFailed(@NonNull LevelPlayAdError levelPlayAdError, @NonNull LevelPlayAdInfo levelPlayAdInfo) {
            Log.c("LevelPlayAds", levelPlayAdError.toString());
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final /* synthetic */ void onAdInfoChanged(LevelPlayAdInfo levelPlayAdInfo) {
            mh.a.d(this, levelPlayAdInfo);
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final void onAdLoadFailed(@NonNull LevelPlayAdError levelPlayAdError) {
            Log.c("LevelPlayAds", levelPlayAdError.toString());
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final void onAdLoaded(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
            this.f78994a.showAd(this.f78995b);
        }

        @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
        public final void onAdDisplayed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
        }
    }

    public class b implements IUnityAdsShowListener {
        @Override // com.unity3d.ads.IUnityAdsShowListener
        public final void onUnityAdsShowStart(String str) {
            u.e = 0;
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public final void onUnityAdsShowClick(String str) {
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public final void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public final void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
        }
    }

    public class c extends InterstitialAdLoadCallback {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Activity f78996b;

        public c(Activity activity) {
            this.f78996b = activity;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public final void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
            interstitialAd.show(this.f78996b);
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
        }
    }

    public class e extends w0.c<Bitmap> {
        public final /* synthetic */ Bitmap[] f;

        /* renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Context f79001g;
        public final /* synthetic */ Media h;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f79002i;

        /* renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f79003j;
        public final /* synthetic */ h7.e k;

        /* renamed from: l, reason: collision with root package name */
        public final /* synthetic */ String f79004l;

        /* renamed from: m, reason: collision with root package name */
        public final /* synthetic */ LatestEpisodes f79005m;

        public e(Bitmap[] bitmapArr, Context context, Media media, String str, String str2, h7.e eVar, String str3, LatestEpisodes latestEpisodes) {
            this.f = bitmapArr;
            this.f79001g = context;
            this.h = media;
            this.f79002i = str;
            this.f79003j = str2;
            this.k = eVar;
            this.f79004l = str3;
            this.f79005m = latestEpisodes;
        }

        @Override // w0.h
        public final void d(@NonNull Object obj, @Nullable x0.f fVar) {
            Bitmap[] bitmapArr = this.f;
            bitmapArr[0] = (Bitmap) obj;
            u.M(this.f79001g.getApplicationContext(), bitmapArr[0], this.h, this.f79002i, this.f79003j, this.k, this.f79004l, this.f79005m);
        }

        @Override // w0.c, w0.h
        public final void f(@Nullable Drawable drawable) {
            Context context = this.f79001g;
            u.M(context.getApplicationContext(), BitmapFactory.decodeResource(context.getApplicationContext().getResources(), R.drawable.placehoder_episodes), this.h, this.f79002i, this.f79003j, this.k, this.f79004l, this.f79005m);
        }

        @Override // w0.h
        public final void a(@Nullable Drawable drawable) {
        }
    }

    public class g implements BannerView.IListener {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Activity f79009b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ s5.u f79010c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ i3 f79011d;
        public final /* synthetic */ l7 f;

        /* renamed from: g, reason: collision with root package name */
        public final /* synthetic */ e2 f79012g;
        public final /* synthetic */ c4 h;

        public g(Activity activity, s5.u uVar, i3 i3Var, l7 l7Var, e2 e2Var, c4 c4Var) {
            this.f79009b = activity;
            this.f79010c = uVar;
            this.f79011d = i3Var;
            this.f = l7Var;
            this.f79012g = e2Var;
            this.h = c4Var;
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public final void onBannerFailedToLoad(BannerView bannerView, BannerErrorInfo bannerErrorInfo) {
            vt.a.f80298a.a("Banner Error%s", bannerErrorInfo);
            Activity activity = this.f79009b;
            if (activity instanceof BaseActivity) {
                this.f79010c.f75489l.setVisibility(8);
                return;
            }
            if (activity instanceof MovieDetailsActivity) {
                this.f79011d.X.setVisibility(8);
                return;
            }
            if (activity instanceof SerieDetailsActivity) {
                this.f.Y.setVisibility(8);
            } else if (activity instanceof AnimeDetailsActivity) {
                this.f79012g.W.setVisibility(8);
            } else if (activity instanceof StreamingetailsActivity) {
                this.h.B.setVisibility(8);
            }
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public final void onBannerLeftApplication(BannerView bannerView) {
            bannerView.destroy();
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public final void onBannerLoaded(BannerView bannerView) {
            Activity activity = this.f79009b;
            if (activity instanceof BaseActivity) {
                this.f79010c.f75489l.setVisibility(0);
            } else if (activity instanceof MovieDetailsActivity) {
                this.f79011d.X.setVisibility(0);
            } else if (activity instanceof SerieDetailsActivity) {
                this.f.Y.setVisibility(0);
            } else if (activity instanceof AnimeDetailsActivity) {
                this.f79012g.W.setVisibility(0);
            } else if (activity instanceof StreamingetailsActivity) {
                this.h.B.setVisibility(0);
            }
            vt.a.f80298a.a(U3.i.f50002s, new Object[0]);
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public final void onBannerClick(BannerView bannerView) {
        }

        @Override // com.unity3d.services.banners.BannerView.IListener
        public final void onBannerShown(BannerView bannerView) {
        }
    }

    public class j implements MaxAdViewAdListener {
        @Override // com.applovin.mediation.MaxAdListener
        public final void onAdClicked(@NonNull MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public final void onAdCollapsed(@NonNull MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public final void onAdDisplayed(@NonNull MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public final void onAdExpanded(@NonNull MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public final void onAdHidden(@NonNull MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public final void onAdLoaded(@NonNull MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public final void onAdDisplayFailed(@NonNull MaxAd maxAd, @NonNull MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public final void onAdLoadFailed(@NonNull String str, @NonNull MaxError maxError) {
        }
    }

    public class k extends MaxNativeAdListener {
        public final /* synthetic */ MaxNativeAdLoader h;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ Activity f79016i;

        /* renamed from: j, reason: collision with root package name */
        public final /* synthetic */ i3 f79017j;
        public final /* synthetic */ l7 k;

        /* renamed from: l, reason: collision with root package name */
        public final /* synthetic */ e2 f79018l;

        /* renamed from: m, reason: collision with root package name */
        public final /* synthetic */ c4 f79019m;

        public k(MaxNativeAdLoader maxNativeAdLoader, Activity activity, i3 i3Var, l7 l7Var, e2 e2Var, c4 c4Var) {
            this.h = maxNativeAdLoader;
            this.f79016i = activity;
            this.f79017j = i3Var;
            this.k = l7Var;
            this.f79018l = e2Var;
            this.f79019m = c4Var;
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public final void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
            if (maxAd != null) {
                this.h.destroy(maxAd);
            }
            Activity activity = this.f79016i;
            if (activity instanceof MovieDetailsActivity) {
                i3 i3Var = this.f79017j;
                i3Var.C.removeAllViews();
                i3Var.C.addView(maxNativeAdView);
                return;
            }
            if (activity instanceof SerieDetailsActivity) {
                l7 l7Var = this.k;
                l7Var.f75175z.removeAllViews();
                l7Var.f75175z.addView(maxNativeAdView);
            } else if (activity instanceof AnimeDetailsActivity) {
                e2 e2Var = this.f79018l;
                e2Var.f74853x.removeAllViews();
                e2Var.f74853x.addView(maxNativeAdView);
            } else if (activity instanceof StreamingetailsActivity) {
                c4 c4Var = this.f79019m;
                c4Var.f74783r.removeAllViews();
                c4Var.f74783r.addView(maxNativeAdView);
            }
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public final void onNativeAdClicked(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
        public final void onNativeAdLoadFailed(String str, MaxError maxError) {
        }
    }

    public class l implements com.facebook.ads.AdListener {
        @Override // com.facebook.ads.AdListener
        public final void onAdClicked(Ad ad2) {
        }

        @Override // com.facebook.ads.AdListener
        public final void onAdLoaded(Ad ad2) {
        }

        @Override // com.facebook.ads.AdListener
        public final void onLoggingImpression(Ad ad2) {
        }

        @Override // com.facebook.ads.AdListener
        public final void onError(Ad ad2, AdError adError) {
        }
    }

    public class m implements IUnityAdsLoadListener {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Activity f79020b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h7.e f79021c;

        public m(Activity activity, h7.e eVar) {
            this.f79020b = activity;
            this.f79021c = eVar;
        }

        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public final void onUnityAdsAdLoaded(String str) {
            h7.e eVar = this.f79021c;
            u.J(this.f79020b, eVar.b().T1(), eVar.b().R1(), eVar);
        }

        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
        }
    }
}
