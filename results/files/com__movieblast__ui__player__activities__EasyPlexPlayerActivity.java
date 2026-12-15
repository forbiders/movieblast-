package com.movieblast.ui.player.activities;

import a6.l0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.q;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.appodeal.ads.Appodeal;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.ext.ima.ImaAdsLoader;
import com.google.android.exoplayer2.ext.ima.ImaUtil;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.source.ads.AdsLoader;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionOverride;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.base.Ascii;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableListIterator;
import com.ironsource.U3;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.movieblast.R;
import com.movieblast.ui.player.activities.EasyPlexPlayerActivity;
import com.movieblast.ui.player.views.EasyPlexPlayerView;
import com.movieblast.ui.viewmodels.PlayerViewModel;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.UnityAds;
import com.vungle.warren.Vungle;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import l8.a1;
import o7.y0;
import o7.z0;
import org.jetbrains.annotations.NotNull;
import s5.i;
import t8.m;
import t8.u;
import t8.v;
import vt.a;

/* loaded from: classes7.dex */
public abstract class EasyPlexPlayerActivity extends ChromeCastActivity implements e8.b, AdsLoader.EventListener {
    public static final /* synthetic */ int B = 0;
    public TrustManager[] A;
    public ViewModelProvider.Factory f;

    /* renamed from: g, reason: collision with root package name */
    public PlayerViewModel f58143g;
    public String h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f58144i;

    /* renamed from: j, reason: collision with root package name */
    public SharedPreferences f58145j;
    public h7.c k;

    /* renamed from: l, reason: collision with root package name */
    public h7.d f58146l;

    /* renamed from: m, reason: collision with root package name */
    public h7.a f58147m;
    public h7.e n;

    /* renamed from: o, reason: collision with root package name */
    public String f58148o;

    /* renamed from: p, reason: collision with root package name */
    public String f58149p;

    /* renamed from: q, reason: collision with root package name */
    public i f58150q;

    /* renamed from: r, reason: collision with root package name */
    public ExoPlayer f58151r;

    /* renamed from: s, reason: collision with root package name */
    public DefaultTrackSelector f58152s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f58153t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f58154u = false;

    /* renamed from: v, reason: collision with root package name */
    public k5.a f58155v;

    /* renamed from: w, reason: collision with root package name */
    public ImaAdsLoader f58156w;

    /* renamed from: x, reason: collision with root package name */
    public DefaultDataSource.Factory f58157x;

    /* renamed from: y, reason: collision with root package name */
    public DefaultMediaSourceFactory f58158y;

    /* renamed from: z, reason: collision with root package name */
    public MaxInterstitialAd f58159z;

    public class a implements Player.Listener {

        /* renamed from: b, reason: collision with root package name */
        public boolean f58160b = false;

        public a() {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void A(Player.Commands commands) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void B(int i2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void C(int i2, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void D(TrackSelectionParameters trackSelectionParameters) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void E(int i2, int i10) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final void F(Tracks tracks) {
            if (this.f58160b) {
                return;
            }
            UnmodifiableListIterator<Tracks.Group> listIterator = tracks.f29220b.listIterator(0);
            Tracks.Group group = null;
            int i2 = -1;
            while (listIterator.hasNext()) {
                Tracks.Group next = listIterator.next();
                if (next.f29224c.f31121d == 1) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= next.f29223b) {
                            break;
                        }
                        Format a10 = next.a(i10);
                        if ("te".equalsIgnoreCase(a10.f28875d) && MimeTypes.AUDIO_AAC.equals(a10.n)) {
                            group = next;
                            i2 = i10;
                            break;
                        }
                        i10++;
                    }
                    if (group != null) {
                        break;
                    }
                }
            }
            if (group == null) {
                UnmodifiableListIterator<Tracks.Group> listIterator2 = tracks.f29220b.listIterator(0);
                while (listIterator2.hasNext()) {
                    Tracks.Group next2 = listIterator2.next();
                    if (next2.f29224c.f31121d == 1) {
                        int i11 = 0;
                        while (true) {
                            if (i11 >= next2.f29223b) {
                                break;
                            }
                            if ("te".equalsIgnoreCase(next2.a(i11).f28875d)) {
                                group = next2;
                                i2 = i11;
                                break;
                            }
                            i11++;
                        }
                        if (group != null) {
                            break;
                        }
                    }
                }
            }
            if (group == null) {
                this.f58160b = true;
                return;
            }
            ExoPlayer exoPlayer = EasyPlexPlayerActivity.this.f58151r;
            exoPlayer.n(exoPlayer.i().a().f(new TrackSelectionOverride(group.f29224c, ImmutableList.A(Integer.valueOf(i2)))).b());
            this.f58160b = true;
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void G(boolean z2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void J(Player player, Player.Events events) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void K(MediaItem mediaItem, int i2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void a(VideoSize videoSize) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void d(Metadata metadata) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void g(PlaybackParameters playbackParameters) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void i(CueGroup cueGroup) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void l(Timeline timeline, int i2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void m(MediaMetadata mediaMetadata) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void n(PlaybackException playbackException) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void o(PlaybackException playbackException) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void onCues(List list) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void onLoadingChanged(boolean z2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void onPlayerStateChanged(boolean z2, int i2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void onPositionDiscontinuity(int i2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void onRenderedFirstFrame() {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void onRepeatModeChanged(int i2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void onShuffleModeEnabledChanged(boolean z2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void onSkipSilenceEnabledChanged(boolean z2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void r(AudioAttributes audioAttributes) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void w(boolean z2, int i2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void y(boolean z2) {
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public final /* synthetic */ void z(int i2) {
        }
    }

    public class b implements IUnityAdsLoadListener {
        public b() {
        }

        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public final void onUnityAdsAdLoaded(String str) {
            EasyPlexPlayerActivity easyPlexPlayerActivity = EasyPlexPlayerActivity.this;
            u.J(easyPlexPlayerActivity, easyPlexPlayerActivity.n.b().T1(), easyPlexPlayerActivity.n.b().R1(), easyPlexPlayerActivity.n);
        }

        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
        }
    }

    public static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58163a;

        static {
            int[] iArr = new int[AdEvent.AdEventType.values().length];
            f58163a = iArr;
            try {
                iArr[AdEvent.AdEventType.AD_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58163a[AdEvent.AdEventType.MIDPOINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58163a[AdEvent.AdEventType.AD_PERIOD_STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58163a[AdEvent.AdEventType.FIRST_QUARTILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f58163a[AdEvent.AdEventType.THIRD_QUARTILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f58163a[AdEvent.AdEventType.STARTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f58163a[AdEvent.AdEventType.ALL_ADS_COMPLETED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f58163a[AdEvent.AdEventType.COMPLETED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f58163a[AdEvent.AdEventType.AD_BREAK_ENDED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f58163a[AdEvent.AdEventType.SKIPPED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f58163a[AdEvent.AdEventType.AD_PERIOD_ENDED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public abstract h8.c G();

    @SuppressLint({"CustomX509TrustManager"})
    public final DefaultDataSource.Factory H() {
        DefaultDataSource.Factory factory;
        if (this.n.b().L1() != 1) {
            return d8.a.a(getApplicationContext());
        }
        this.A = new TrustManager[]{new z0()};
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, this.A, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
        } catch (KeyManagementException | NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        Context applicationContext = getApplicationContext();
        int i2 = d8.a.f63973a;
        synchronized (d8.a.class) {
            factory = new DefaultDataSource.Factory(applicationContext.getApplicationContext(), d8.a.b());
        }
        return factory;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @SuppressLint({"WrongConstant"})
    public final MediaSource I(k5.a aVar) {
        MediaItem a10;
        String str;
        UUID uuid;
        UUID uuid2;
        String e = this.f58147m.b().b() == 1 ? t8.c.f78952r : this.f58147m.b().e();
        int i2 = aVar.f68426l;
        String str2 = aVar.f68433t;
        if (i2 == 1 && (str = aVar.f68427m) != null) {
            Uri b10 = aVar.b();
            String str3 = aVar.n;
            if (b10 != null) {
                MediaItem.SubtitleConfiguration.Builder builder = new MediaItem.SubtitleConfiguration.Builder(aVar.b());
                builder.f29017b = u.m(aVar.b());
                builder.f29018c = Locale.getDefault().getLanguage();
                builder.f29019d = 1;
                MediaItem.SubtitleConfiguration subtitleConfiguration = new MediaItem.SubtitleConfiguration(builder);
                MediaItem.Builder builder2 = new MediaItem.Builder();
                builder2.f28938i = new MediaItem.AdsConfiguration(new MediaItem.AdsConfiguration.Builder(Uri.parse(e)));
                Object[] objArr = {subtitleConfiguration};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                builder2.h = ImmutableList.t(Collections.unmodifiableList(arrayList));
                builder2.f28934b = Uri.parse(str2);
                builder2.f28935c = MimeTypes.APPLICATION_MPD;
                String lowerCase = Ascii.toLowerCase(str);
                lowerCase.getClass();
                switch (lowerCase) {
                    case "playready":
                        uuid2 = C.e;
                        break;
                    case "widevine":
                        uuid2 = C.f28713d;
                        break;
                    case "clearkey":
                        uuid2 = C.f28712c;
                        break;
                    default:
                        try {
                            uuid2 = UUID.fromString(str);
                            break;
                        } catch (RuntimeException unused) {
                            uuid2 = null;
                            break;
                        }
                }
                Objects.requireNonNull(uuid2);
                MediaItem.DrmConfiguration.Builder builder3 = new MediaItem.DrmConfiguration.Builder(uuid2);
                builder3.f28969b = str3 != null ? Uri.parse(str3) : null;
                builder2.b(new MediaItem.DrmConfiguration(builder3));
                a10 = builder2.a();
            } else {
                MediaItem.Builder builder4 = new MediaItem.Builder();
                builder4.f28938i = new MediaItem.AdsConfiguration(new MediaItem.AdsConfiguration.Builder(Uri.parse(e)));
                builder4.f28934b = Uri.parse(str2);
                builder4.f28935c = MimeTypes.APPLICATION_MPD;
                MutableLiveData<String> mutableLiveData = u.f78984a;
                String lowerCase2 = Ascii.toLowerCase(str);
                lowerCase2.getClass();
                switch (lowerCase2.hashCode()) {
                    case -1860423953:
                        if (lowerCase2.equals("playready")) {
                            break;
                        }
                        break;
                    case -1400551171:
                        if (lowerCase2.equals("widevine")) {
                            break;
                        }
                        break;
                    case 790309106:
                        if (lowerCase2.equals("clearkey")) {
                            break;
                        }
                        break;
                }
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Switch insn not found in header
                    	at java.base/java.util.Objects.requireNonNull(Objects.java:235)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    */
                /*
                    Method dump skipped, instructions count: 720
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.movieblast.ui.player.activities.EasyPlexPlayerActivity.I(k5.a):com.google.android.exoplayer2.source.MediaSource");
            }

            public final ImaAdsLoader J() {
                boolean z2 = l0.f(this.k) == 0;
                boolean z3 = this.f58147m.b().e() != null;
                boolean z10 = this.n.b().s() != 0;
                if (z2 && z3 && z10) {
                    if (this.f58156w == null) {
                        ImaAdsLoader.Builder builder = new ImaAdsLoader.Builder(getApplicationContext());
                        builder.f29777b = new AdEvent.AdEventListener() { // from class: o7.y0
                            @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
                            public final void onAdEvent(AdEvent adEvent) {
                                boolean z11 = false;
                                int i2 = EasyPlexPlayerActivity.B;
                                EasyPlexPlayerActivity easyPlexPlayerActivity = EasyPlexPlayerActivity.this;
                                easyPlexPlayerActivity.getClass();
                                AdEvent.AdEventType type = adEvent.getType();
                                a.C2016a c2016a = vt.a.f80298a;
                                c2016a.e("Ad Event Type: %s", type);
                                Ad ad2 = adEvent.getAd();
                                if (ad2 == null) {
                                    c2016a.h("Ad is null for event: %s", type);
                                }
                                switch (EasyPlexPlayerActivity.c.f58163a[type.ordinal()]) {
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                        if (ad2 != null && ad2.isSkippable()) {
                                            z11 = true;
                                        }
                                        q7.a aVar = (q7.a) easyPlexPlayerActivity.f58150q.R.getPlayerController();
                                        aVar.f73629h0.set(Boolean.TRUE);
                                        aVar.f73634k0.set(Boolean.valueOf(z11));
                                        break;
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                        q7.a aVar2 = (q7.a) easyPlexPlayerActivity.f58150q.R.getPlayerController();
                                        ObservableField<Boolean> observableField = aVar2.f73629h0;
                                        Boolean bool = Boolean.FALSE;
                                        observableField.set(bool);
                                        aVar2.f73634k0.set(bool);
                                        if (easyPlexPlayerActivity.f58154u) {
                                            ((q7.a) easyPlexPlayerActivity.f58150q.R.getPlayerController()).f73659x0.x();
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        this.f58156w = new ImaAdsLoader(builder.f29776a, new ImaUtil.Configuration(builder.f29778c, builder.f29779d, builder.e, builder.f29780g, builder.h, builder.f, (y0) builder.f29777b), builder.f29781i);
                    }
                    this.f58156w.h(this.f58151r);
                }
                return this.f58156w;
            }

            public final e8.c K() {
                if (this.f58150q.R.getPlayerController() != null) {
                    return this.f58150q.R.getPlayerController();
                }
                return null;
            }

            public void L() {
                DefaultTrackSelector.Parameters parameters;
                DefaultRenderersFactory defaultRenderersFactory;
                if (this.f58151r == null) {
                    DefaultMediaSourceFactory defaultMediaSourceFactory = new DefaultMediaSourceFactory(this.f58157x);
                    defaultMediaSourceFactory.f30903c = new a7.f(this, 8);
                    defaultMediaSourceFactory.f30904d = this.f58150q.R;
                    this.f58158y = defaultMediaSourceFactory;
                    DefaultLoadControl.Builder builder = new DefaultLoadControl.Builder();
                    Assertions.f(!builder.f28744g);
                    DefaultLoadControl.b(2500, 0, "bufferForPlaybackMs", "0");
                    DefaultLoadControl.b(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    DefaultLoadControl.b(100000, 2500, "minBufferMs", "bufferForPlaybackMs");
                    DefaultLoadControl.b(100000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    DefaultLoadControl.b(U3.b.f49898c, 100000, "maxBufferMs", "minBufferMs");
                    builder.f28741b = 100000;
                    builder.f28742c = U3.b.f49898c;
                    builder.f28743d = 2500;
                    builder.e = 5000;
                    Assertions.f(!builder.f28744g);
                    builder.f28744g = true;
                    if (builder.f28740a == null) {
                        builder.f28740a = new DefaultAllocator();
                    }
                    final DefaultLoadControl defaultLoadControl = new DefaultLoadControl(builder.f28740a, builder.f28741b, builder.f28742c, builder.f28743d, builder.e, builder.f);
                    DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(getApplicationContext());
                    this.f58152s = defaultTrackSelector;
                    synchronized (defaultTrackSelector.f32441c) {
                        parameters = defaultTrackSelector.f32443g;
                    }
                    parameters.getClass();
                    DefaultTrackSelector.Parameters.Builder builder2 = new DefaultTrackSelector.Parameters.Builder(parameters);
                    builder2.L = true;
                    UnmodifiableListIterator<Object> unmodifiableListIterator = ImmutableList.f39420c;
                    ImmutableList.Builder builder3 = new ImmutableList.Builder();
                    for (String str : new String[]{"te"}) {
                        str.getClass();
                        builder3.i(Util.Q(str));
                    }
                    builder2.n = builder3.j();
                    defaultTrackSelector.q(new DefaultTrackSelector.Parameters(builder2));
                    Context applicationContext = getApplicationContext();
                    boolean z2 = this.f58145j.getBoolean("enable_extentions", true);
                    boolean z3 = this.f58145j.getBoolean("enable_software_extentions", false);
                    int i2 = d8.a.f63973a;
                    if (z2) {
                        defaultRenderersFactory = new DefaultRenderersFactory(applicationContext.getApplicationContext());
                        defaultRenderersFactory.f28751c = 1;
                        defaultRenderersFactory.e = z3;
                    } else {
                        defaultRenderersFactory = new DefaultRenderersFactory(applicationContext.getApplicationContext());
                        defaultRenderersFactory.e = z3;
                    }
                    ExoPlayer.Builder builder4 = new ExoPlayer.Builder(getApplicationContext(), defaultRenderersFactory);
                    final DefaultMediaSourceFactory defaultMediaSourceFactory2 = this.f58158y;
                    Assertions.f(!builder4.f28778t);
                    defaultMediaSourceFactory2.getClass();
                    builder4.f28767d = new Supplier() { // from class: com.google.android.exoplayer2.f
                        @Override // com.google.common.base.Supplier
                        public final Object get() {
                            return MediaSource.Factory.this;
                        }
                    };
                    DefaultTrackSelector defaultTrackSelector2 = this.f58152s;
                    Assertions.f(!builder4.f28778t);
                    defaultTrackSelector2.getClass();
                    builder4.e = new q(defaultTrackSelector2, 1);
                    Assertions.f(!builder4.f28778t);
                    builder4.f = new Supplier() { // from class: com.google.android.exoplayer2.b
                        @Override // com.google.common.base.Supplier
                        public final Object get() {
                            return defaultLoadControl;
                        }
                    };
                    this.f58151r = builder4.a();
                    if (this.n.b().f1() != null && android.support.v4.media.session.i.s(this.n, "stereo")) {
                        this.f58151r.A(new a());
                    }
                    AudioAttributes.Builder builder5 = new AudioAttributes.Builder();
                    builder5.f29356c = 1;
                    builder5.f29354a = 3;
                    this.f58151r.c(builder5.a());
                    this.f58151r.D(new g8.a());
                    ImaAdsLoader imaAdsLoader = this.f58156w;
                    if (imaAdsLoader != null) {
                        imaAdsLoader.h(this.f58151r);
                    }
                    this.f58150q.R.p(this.f58151r, this);
                    this.f58150q.R.setMediaModel(this.f58155v);
                }
            }

            public abstract void M();

            public void N() {
                if (this.f58151r != null) {
                    P();
                    this.f58151r.release();
                    this.f58151r = null;
                    this.f58152s = null;
                }
                this.f58153t = false;
                ImaAdsLoader imaAdsLoader = this.f58156w;
                if (imaAdsLoader != null) {
                    imaAdsLoader.g();
                    this.f58156w.h(null);
                }
            }

            public final void O() {
                if (this.f58145j.getBoolean("wifi_check", false) && m.b(getApplicationContext())) {
                    this.f58150q.f74995c0.setVisibility(0);
                    this.f58150q.f74993b0.setOnClickListener(new com.movieblast.ui.streaming.c(this, 7));
                } else if (this.f58145j.getString(this.f58148o, this.f58149p).equals(this.f58149p)) {
                    finishAffinity();
                }
                if (!this.f58144i) {
                    finishAffinity();
                    return;
                }
                L();
                if (this.f58150q.R.getControlView() != null) {
                    ((q7.a) this.f58150q.R.getPlayerController()).n0(true);
                }
                this.f58153t = true;
                M();
                ((q7.a) this.f58150q.R.getPlayerController()).n0(true);
            }

            public abstract void P();

            public /* synthetic */ void c(AdPlaybackState adPlaybackState) {
            }

            @Override // e8.b
            public final boolean isActive() {
                return this.f58153t;
            }

            @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
            public final void onConfigurationChanged(@NotNull Configuration configuration) {
                super.onConfigurationChanged(configuration);
                u.o(this, true, 5000);
            }

            @Override // com.movieblast.ui.player.activities.ChromeCastActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
            public void onCreate(Bundle bundle) {
                super.onCreate(bundle);
                String string = getResources().getString(R.string.no_media_error_message);
                Bundle extras = getIntent() != null ? getIntent().getExtras() : null;
                if (extras != null) {
                    this.f58155v = (k5.a) extras.getSerializable("easyplex_media_key");
                }
                if (this.f58155v == null) {
                    Log.e("PLAYER", string);
                    finish();
                }
                u.o(this, true, 5000);
                this.f58157x = H();
                u.w(this.n.b().H0(), this);
                i iVar = (i) DataBindingUtil.setContentView(this, R.layout.activity_easyplex_player);
                this.f58150q = iVar;
                iVar.R.requestFocus();
                this.f58150q.Z.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                EasyPlexPlayerView easyPlexPlayerView = this.f58150q.R;
                h8.c G = G();
                if (G == null) {
                    easyPlexPlayerView.getClass();
                } else {
                    View findViewById = easyPlexPlayerView.findViewById(R.id.exo_controller_placeholder);
                    if (findViewById != null) {
                        easyPlexPlayerView.J = G;
                        ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
                        int indexOfChild = viewGroup.indexOfChild(findViewById);
                        viewGroup.removeView(findViewById);
                        viewGroup.addView(easyPlexPlayerView.J, indexOfChild);
                    } else {
                        easyPlexPlayerView.J = null;
                    }
                }
                String a02 = this.n.b().a0();
                if (!getString(R.string.applovin).equals(a02)) {
                    if (getString(R.string.vungle).equals(a02)) {
                        Vungle.loadAd(this.n.b().f2(), new a1(1));
                    }
                } else {
                    if (this.n.b().B() != 1 || this.n.b().D() == null || this.n.b().D().isEmpty()) {
                        return;
                    }
                    MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(this.n.b().D(), getApplicationContext());
                    this.f58159z = maxInterstitialAd;
                    maxInterstitialAd.loadAd();
                }
            }

            @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
            public final void onDestroy() {
                super.onDestroy();
                if (this.n.b().s0() == 1 && l0.f(this.k) == 0) {
                    String X = this.n.b().X();
                    if (getString(R.string.wortise).equals(X)) {
                        u.L(getApplicationContext(), this.n.b().n2(), this.n.b().p2(), this.n.b().o2());
                    } else if (getString(R.string.applovin).equals(X) && this.f58159z != null) {
                        int B2 = this.n.b().B();
                        int C = this.n.b().C();
                        boolean isReady = this.f58159z.isReady();
                        MaxInterstitialAd maxInterstitialAd = this.f58159z;
                        int i2 = u.f78988g + 1;
                        u.f78988g = i2;
                        if (B2 == 1 && C <= i2 && isReady) {
                            maxInterstitialAd.showAd();
                            maxInterstitialAd.setListener(new io.sentry.config.b());
                        }
                    } else if (getString(R.string.vungle).equals(X)) {
                        int d22 = this.n.b().d2();
                        int g2 = this.n.b().g2();
                        h7.e eVar = this.n;
                        int i10 = u.h + 1;
                        u.h = i10;
                        if (d22 == 1 && g2 <= i10) {
                            Vungle.loadAd(eVar.b().e2(), new v(eVar));
                        }
                    } else if (getString(R.string.ironsource).equals(X)) {
                        u.C(this, this.n.b().U0(), this.n.b().W0(), this.n);
                    } else if (getString(R.string.unityads).equals(X)) {
                        UnityAds.load(this.n.b().P1(), new b());
                    } else if (getString(R.string.admob).equals(X)) {
                        u.B(this, this.n.b().e(), this.n.b().f(), this.n.b().o());
                    } else if (getString(R.string.appodeal).equals(X)) {
                        int N = this.n.b().N();
                        MutableLiveData<String> mutableLiveData = u.f78984a;
                        if (N == 1) {
                            Appodeal.show(this, 3);
                        }
                    }
                }
                if (this.A != null) {
                    this.A = null;
                }
                this.f58150q.R.n();
            }

            @Override // androidx.activity.ComponentActivity, android.app.Activity
            public void onNewIntent(Intent intent) {
                super.onNewIntent(intent);
                N();
                setIntent(intent);
            }

            @Override // com.movieblast.ui.player.activities.ChromeCastActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
            public final void onPause() {
                super.onPause();
                if (Util.f33110a <= 23) {
                    N();
                }
                P();
                this.f58154u = false;
            }

            @Override // com.movieblast.ui.player.activities.ChromeCastActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
            public void onResume() {
                super.onResume();
                if (Util.f33110a <= 23 || this.f58151r == null) {
                    O();
                }
                this.f58154u = true;
            }

            @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
            public final void onStart() {
                super.onStart();
                if (Util.f33110a > 23) {
                    O();
                }
                this.f58154u = true;
            }

            @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
            public final void onStop() {
                super.onStop();
                if (Util.f33110a > 23) {
                    N();
                }
                this.f58154u = false;
            }

            @Override // android.app.Activity, android.view.Window.Callback
            public final void onWindowFocusChanged(boolean z2) {
                super.onWindowFocusChanged(z2);
                if (z2) {
                    u.o(this, true, 0);
                }
            }

            public /* synthetic */ void r(AdsMediaSource.AdLoadException adLoadException, DataSpec dataSpec) {
            }
        }
