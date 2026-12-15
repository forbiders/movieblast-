package com.movieblast.ui.player.activities;

import a6.a4;
import a6.g0;
import a6.i0;
import a6.j0;
import a6.l0;
import a6.m0;
import a6.n0;
import a6.p1;
import a6.r1;
import a6.z1;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.databinding.ObservableField;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.webkit.ProxyConfig;
import b7.t;
import c7.c2;
import c7.w0;
import com.adcolony.sdk.o3;
import com.amazon.device.ads.DtbConstants;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.appodeal.ads.Appodeal;
import com.google.android.exoplayer2.BasePlayer;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.ext.ima.ImaAdsLoader;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.UnmodifiableListIterator;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.movieblast.EasyPlexApp;
import com.movieblast.R;
import com.movieblast.data.local.entity.History;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.genres.Genre;
import com.movieblast.data.model.genres.GenresByID;
import com.movieblast.data.model.media.Resume;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer.d;
import com.movieblast.ui.viewmodels.PlayerViewModel;
import com.movieblast.util.NativeUtils;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.vungle.warren.Vungle;
import g8.b;
import g8.c;
import i1.b;
import java.lang.ref.WeakReference;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import o7.a0;
import o7.e0;
import o7.p;
import o7.r;
import o7.r0;
import o7.v;
import o7.v0;
import o7.w;
import o7.x;
import o7.x0;
import org.jetbrains.annotations.NotNull;
import p7.b1;
import p7.c1;
import p7.h0;
import p7.j2;
import p7.o1;
import p7.q;
import p7.r2;
import p7.w2;
import p7.y1;
import p7.z0;
import r5.m;
import s5.o7;
import t8.u;

/* loaded from: classes7.dex */
public class EasyPlexMainPlayer extends EasyPlexPlayerActivity implements e8.a, h0, DialogInterface.OnDismissListener {

    /* renamed from: r0, reason: collision with root package name */
    public static final /* synthetic */ int f58091r0 = 0;
    public String C;
    public MaxInterstitialAd D;
    public k5.a E;
    public InterstitialAd I;
    public i1.b J;
    public c8.a K;
    public v7.b L;
    public b8.a M;
    public b8.b N;
    public d5.a O;
    public d5.c P;
    public y7.a Q;
    public v7.a R;
    public e8.d S;
    public g8.b T;
    public h7.g U;
    public SharedPreferences.Editor V;
    public m W;
    public r5.a X;
    public z0 Y;
    public p7.f Z;

    /* renamed from: a0, reason: collision with root package name */
    public c1 f58092a0;

    /* renamed from: b0, reason: collision with root package name */
    public y1 f58093b0;

    /* renamed from: c0, reason: collision with root package name */
    public q f58094c0;

    /* renamed from: d0, reason: collision with root package name */
    public j2 f58095d0;

    /* renamed from: e0, reason: collision with root package name */
    public w2 f58096e0;

    /* renamed from: f0, reason: collision with root package name */
    public b1 f58097f0;

    /* renamed from: g0, reason: collision with root package name */
    public o1 f58098g0;

    /* renamed from: h0, reason: collision with root package name */
    public r2 f58099h0;

    /* renamed from: j0, reason: collision with root package name */
    public BottomSheetBehavior f58101j0;

    /* renamed from: k0, reason: collision with root package name */
    public BottomSheetDialog f58102k0;

    /* renamed from: m0, reason: collision with root package name */
    public History f58104m0;

    /* renamed from: n0, reason: collision with root package name */
    public Resume f58105n0;

    /* renamed from: o0, reason: collision with root package name */
    public String f58106o0;

    /* renamed from: p0, reason: collision with root package name */
    public final PagedList.Config f58107p0;

    /* renamed from: q0, reason: collision with root package name */
    public final PagedList.Config f58108q0;
    public final sm.a F = new sm.a();
    public boolean G = false;
    public int H = 0;

    /* renamed from: i0, reason: collision with root package name */
    public EasyPlexMainPlayer f58100i0 = this;

    /* renamed from: l0, reason: collision with root package name */
    public final MutableLiveData<String> f58103l0 = new MutableLiveData<>();

    public class d implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f58110a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f58111b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ c5.b f58112c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f58113d;
        public final /* synthetic */ String e;
        public final /* synthetic */ int f;

        /* renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f58114g;
        public final /* synthetic */ int h;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f58115i;

        /* renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f58116j;
        public final /* synthetic */ int k;

        public d(String str, String str2, c5.b bVar, int i2, String str3, int i10, int i11, int i12, String str4, String str5, int i13) {
            this.f58110a = str;
            this.f58111b = str2;
            this.f58112c = bVar;
            this.f58113d = i2;
            this.e = str3;
            this.f = i10;
            this.f58114g = i11;
            this.h = i12;
            this.f58115i = str4;
            this.f58116j = str5;
            this.k = i13;
        }

        @Override // i1.b.a
        public final void a(final ArrayList<k1.a> arrayList, boolean z2) {
            EasyPlexMainPlayer easyPlexMainPlayer = EasyPlexMainPlayer.this;
            if (z2) {
                if (arrayList != null) {
                    CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        charSequenceArr[i2] = arrayList.get(i2).f68414b;
                    }
                    if (!easyPlexMainPlayer.isFinishing()) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(easyPlexMainPlayer, R.style.MyAlertDialogTheme);
                        builder.setTitle(easyPlexMainPlayer.getString(R.string.select_qualities));
                        builder.setCancelable(true);
                        final String str = this.f58116j;
                        final int i10 = this.k;
                        final String str2 = this.f58110a;
                        final String str3 = this.f58111b;
                        final c5.b bVar = this.f58112c;
                        final int i11 = this.f58113d;
                        final String str4 = this.e;
                        final int i12 = this.f;
                        final int i13 = this.f58114g;
                        final int i14 = this.h;
                        final String str5 = this.f58115i;
                        builder.setItems(charSequenceArr, new DialogInterface.OnClickListener() { // from class: o7.n

                            /* renamed from: d, reason: collision with root package name */
                            public final /* synthetic */ String f71050d = "1";

                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i15) {
                                EasyPlexMainPlayer easyPlexMainPlayer2 = EasyPlexMainPlayer.this;
                                String W = ((q7.a) easyPlexMainPlayer2.K()).W();
                                String str6 = ((k1.a) arrayList.get(i15)).f68415c;
                                c5.b bVar2 = bVar;
                                List<h5.a> e = bVar2.e();
                                int i16 = i11;
                                k5.a c2 = k5.a.c(W, null, str2, this.f71050d, str3, str6, e.get(i16).o(), null, bVar2.e().get(i16).i(), ((q7.a) easyPlexMainPlayer2.K()).T(), String.valueOf(bVar2.e().get(i16).i()), str4, bVar2.e().get(i16).k(), ((q7.a) easyPlexMainPlayer2.K()).T(), Integer.valueOf(i16), String.valueOf(bVar2.e().get(i16).i()), ((q7.a) easyPlexMainPlayer2.K()).b0(), i12, ((q7.a) easyPlexMainPlayer2.K()).t(), ((q7.a) easyPlexMainPlayer2.K()).O(), i13, i14, ((q7.a) easyPlexMainPlayer2.K()).P(), ((q7.a) easyPlexMainPlayer2.K()).U(), Float.parseFloat(bVar2.e().get(i16).r()), str5, str, i10);
                                easyPlexMainPlayer2.E = c2;
                                easyPlexMainPlayer2.d0(c2);
                            }
                        });
                        builder.show();
                    }
                } else {
                    Toast.makeText(easyPlexMainPlayer, "NULL", 0).show();
                }
                return;
            }
            String W = ((q7.a) easyPlexMainPlayer.K()).W();
            String str6 = arrayList.get(0).f68415c;
            c5.b bVar2 = this.f58112c;
            List<h5.a> e = bVar2.e();
            int i15 = this.f58113d;
            String o3 = e.get(i15).o();
            Integer i16 = bVar2.e().get(i15).i();
            String T = ((q7.a) easyPlexMainPlayer.K()).T();
            String valueOf = String.valueOf(bVar2.e().get(i15).i());
            String k = bVar2.e().get(i15).k();
            String T2 = ((q7.a) easyPlexMainPlayer.K()).T();
            Integer valueOf2 = Integer.valueOf(i15);
            String valueOf3 = String.valueOf(bVar2.e().get(i15).i());
            Integer b02 = ((q7.a) easyPlexMainPlayer.K()).b0();
            String t2 = ((q7.a) easyPlexMainPlayer.K()).t();
            String O = ((q7.a) easyPlexMainPlayer.K()).O();
            String P = ((q7.a) easyPlexMainPlayer.K()).P();
            String U = ((q7.a) easyPlexMainPlayer.K()).U();
            float parseFloat = Float.parseFloat(bVar2.e().get(i15).r());
            k5.a c2 = k5.a.c(W, null, this.f58110a, "1", this.f58111b, str6, o3, null, i16, T, valueOf, this.e, k, T2, valueOf2, valueOf3, b02, this.f, t2, O, this.f58114g, this.h, P, U, parseFloat, this.f58115i, this.f58116j, this.k);
            easyPlexMainPlayer.E = c2;
            easyPlexMainPlayer.d0(c2);
        }

        @Override // i1.b.a
        public final void onError() {
            Toast.makeText(EasyPlexMainPlayer.this, "Error", 0).show();
        }
    }

    public class e implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f58118a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f58119b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ c5.b f58120c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f58121d;
        public final /* synthetic */ String e;
        public final /* synthetic */ int f;

        /* renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f58122g;
        public final /* synthetic */ int h;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f58123i;

        /* renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f58124j;
        public final /* synthetic */ int k;

        public e(String str, String str2, c5.b bVar, int i2, String str3, int i10, int i11, int i12, String str4, String str5, int i13) {
            this.f58118a = str;
            this.f58119b = str2;
            this.f58120c = bVar;
            this.f58121d = i2;
            this.e = str3;
            this.f = i10;
            this.f58122g = i11;
            this.h = i12;
            this.f58123i = str4;
            this.f58124j = str5;
            this.k = i13;
        }

        @Override // i1.b.a
        public final void a(final ArrayList<k1.a> arrayList, boolean z2) {
            EasyPlexMainPlayer easyPlexMainPlayer = EasyPlexMainPlayer.this;
            if (z2) {
                if (arrayList != null) {
                    CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        charSequenceArr[i2] = arrayList.get(i2).f68414b;
                    }
                    if (!easyPlexMainPlayer.isFinishing()) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(easyPlexMainPlayer, R.style.MyAlertDialogTheme);
                        builder.setTitle(easyPlexMainPlayer.getString(R.string.select_qualities));
                        builder.setCancelable(true);
                        final String str = this.f58124j;
                        final int i10 = this.k;
                        final String str2 = this.f58118a;
                        final String str3 = this.f58119b;
                        final c5.b bVar = this.f58120c;
                        final int i11 = this.f58121d;
                        final String str4 = this.e;
                        final int i12 = this.f;
                        final int i13 = this.f58122g;
                        final int i14 = this.h;
                        final String str5 = this.f58123i;
                        builder.setItems(charSequenceArr, new DialogInterface.OnClickListener() { // from class: o7.o

                            /* renamed from: d, reason: collision with root package name */
                            public final /* synthetic */ String f71062d = "1";

                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i15) {
                                EasyPlexMainPlayer easyPlexMainPlayer2 = EasyPlexMainPlayer.this;
                                String W = ((q7.a) easyPlexMainPlayer2.K()).W();
                                String str6 = ((k1.a) arrayList.get(i15)).f68415c;
                                c5.b bVar2 = bVar;
                                List<h5.a> e = bVar2.e();
                                int i16 = i11;
                                k5.a c2 = k5.a.c(W, null, str2, this.f71062d, str3, str6, e.get(i16).o(), null, bVar2.e().get(i16).i(), ((q7.a) easyPlexMainPlayer2.K()).T(), String.valueOf(bVar2.e().get(i16).i()), str4, bVar2.e().get(i16).k(), ((q7.a) easyPlexMainPlayer2.K()).T(), Integer.valueOf(i16), String.valueOf(bVar2.e().get(i16).i()), ((q7.a) easyPlexMainPlayer2.K()).b0(), i12, ((q7.a) easyPlexMainPlayer2.K()).t(), ((q7.a) easyPlexMainPlayer2.K()).O(), i13, i14, ((q7.a) easyPlexMainPlayer2.K()).P(), ((q7.a) easyPlexMainPlayer2.K()).U(), Float.parseFloat(bVar2.e().get(i16).r()), str5, str, i10);
                                easyPlexMainPlayer2.E = c2;
                                easyPlexMainPlayer2.d0(c2);
                            }
                        });
                        builder.show();
                    }
                } else {
                    Toast.makeText(easyPlexMainPlayer, "NULL", 0).show();
                }
                return;
            }
            String W = ((q7.a) easyPlexMainPlayer.K()).W();
            String str6 = arrayList.get(0).f68415c;
            c5.b bVar2 = this.f58120c;
            List<h5.a> e = bVar2.e();
            int i15 = this.f58121d;
            String o3 = e.get(i15).o();
            Integer i16 = bVar2.e().get(i15).i();
            String T = ((q7.a) easyPlexMainPlayer.K()).T();
            String valueOf = String.valueOf(bVar2.e().get(i15).i());
            String k = bVar2.e().get(i15).k();
            String T2 = ((q7.a) easyPlexMainPlayer.K()).T();
            Integer valueOf2 = Integer.valueOf(i15);
            String valueOf3 = String.valueOf(bVar2.e().get(i15).i());
            Integer b02 = ((q7.a) easyPlexMainPlayer.K()).b0();
            String t2 = ((q7.a) easyPlexMainPlayer.K()).t();
            String O = ((q7.a) easyPlexMainPlayer.K()).O();
            String P = ((q7.a) easyPlexMainPlayer.K()).P();
            String U = ((q7.a) easyPlexMainPlayer.K()).U();
            float parseFloat = Float.parseFloat(bVar2.e().get(i15).r());
            k5.a c2 = k5.a.c(W, null, this.f58118a, "1", this.f58119b, str6, o3, null, i16, T, valueOf, this.e, k, T2, valueOf2, valueOf3, b02, this.f, t2, O, this.f58122g, this.h, P, U, parseFloat, this.f58123i, this.f58124j, this.k);
            easyPlexMainPlayer.E = c2;
            easyPlexMainPlayer.d0(c2);
        }

        @Override // i1.b.a
        public final void onError() {
            Toast.makeText(EasyPlexMainPlayer.this, "Error", 0).show();
        }
    }

    public class j implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f58130a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f58131b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f58132c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Integer f58133d;
        public final /* synthetic */ c5.b e;
        public final /* synthetic */ int f;

        /* renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f58134g;
        public final /* synthetic */ int h;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ int f58135i;

        /* renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f58136j;
        public final /* synthetic */ String k;

        /* renamed from: l, reason: collision with root package name */
        public final /* synthetic */ int f58137l;

        public j(String str, String str2, String str3, Integer num, c5.b bVar, int i2, int i10, int i11, int i12, String str4, String str5, int i13) {
            this.f58130a = str;
            this.f58131b = str2;
            this.f58132c = str3;
            this.f58133d = num;
            this.e = bVar;
            this.f = i2;
            this.f58134g = i10;
            this.h = i11;
            this.f58135i = i12;
            this.f58136j = str4;
            this.k = str5;
            this.f58137l = i13;
        }

        @Override // i1.b.a
        public final void a(final ArrayList<k1.a> arrayList, boolean z2) {
            EasyPlexMainPlayer easyPlexMainPlayer = EasyPlexMainPlayer.this;
            if (!z2) {
                String W = ((q7.a) easyPlexMainPlayer.K()).W();
                String str = arrayList.get(0).f68415c;
                String T = ((q7.a) easyPlexMainPlayer.K()).T();
                c5.b bVar = this.e;
                List<h5.a> e = bVar.e();
                int i2 = this.f;
                String valueOf = String.valueOf(e.get(i2).i());
                String k = bVar.e().get(i2).k();
                String T2 = ((q7.a) easyPlexMainPlayer.K()).T();
                Integer valueOf2 = Integer.valueOf(i2);
                String valueOf3 = String.valueOf(bVar.e().get(i2).i());
                Integer b02 = ((q7.a) easyPlexMainPlayer.K()).b0();
                String t2 = ((q7.a) easyPlexMainPlayer.K()).t();
                String O = ((q7.a) easyPlexMainPlayer.K()).O();
                String P = ((q7.a) easyPlexMainPlayer.K()).P();
                String U = ((q7.a) easyPlexMainPlayer.K()).U();
                float parseFloat = Float.parseFloat(bVar.e().get(i2).r());
                k5.a c2 = k5.a.c(W, null, this.f58130a, "anime", this.f58131b, str, this.f58132c, null, this.f58133d, T, valueOf, null, k, T2, valueOf2, valueOf3, b02, this.f58134g, t2, O, this.h, this.f58135i, P, U, parseFloat, this.f58136j, this.k, this.f58137l);
                easyPlexMainPlayer.E = c2;
                easyPlexMainPlayer.d0(c2);
                return;
            }
            if (arrayList != null) {
                CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    charSequenceArr[i10] = arrayList.get(i10).f68414b;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(easyPlexMainPlayer, R.style.MyAlertDialogTheme);
                builder.setTitle(easyPlexMainPlayer.getString(R.string.select_qualities));
                builder.setCancelable(true);
                final String str2 = this.k;
                final int i11 = this.f58137l;
                final String str3 = this.f58130a;
                final String str4 = this.f58131b;
                final String str5 = this.f58132c;
                final Integer num = this.f58133d;
                final c5.b bVar2 = this.e;
                final int i12 = this.f;
                final int i13 = this.f58134g;
                final int i14 = this.h;
                final int i15 = this.f58135i;
                final String str6 = this.f58136j;
                builder.setItems(charSequenceArr, new DialogInterface.OnClickListener() { // from class: o7.y

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ String f71113d = "anime";

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i16) {
                        EasyPlexMainPlayer easyPlexMainPlayer2 = EasyPlexMainPlayer.this;
                        String W2 = ((q7.a) easyPlexMainPlayer2.K()).W();
                        String str7 = ((k1.a) arrayList.get(i16)).f68415c;
                        String T3 = ((q7.a) easyPlexMainPlayer2.K()).T();
                        c5.b bVar3 = bVar2;
                        List<h5.a> e2 = bVar3.e();
                        int i17 = i12;
                        k5.a c10 = k5.a.c(W2, null, str3, this.f71113d, str4, str7, str5, null, num, T3, String.valueOf(e2.get(i17).i()), null, bVar3.e().get(i17).k(), ((q7.a) easyPlexMainPlayer2.K()).T(), Integer.valueOf(i17), String.valueOf(bVar3.e().get(i17).i()), ((q7.a) easyPlexMainPlayer2.K()).b0(), i13, ((q7.a) easyPlexMainPlayer2.K()).t(), ((q7.a) easyPlexMainPlayer2.K()).O(), i14, i15, ((q7.a) easyPlexMainPlayer2.K()).P(), ((q7.a) easyPlexMainPlayer2.K()).U(), Float.parseFloat(bVar3.e().get(i17).r()), str6, str2, i11);
                        easyPlexMainPlayer2.E = c10;
                        easyPlexMainPlayer2.d0(c10);
                    }
                });
                builder.show();
            } else {
                Toast.makeText(easyPlexMainPlayer, "NULL", 0).show();
            }
        }

        @Override // i1.b.a
        public final void onError() {
            Toast.makeText(EasyPlexMainPlayer.this, "Error", 0).show();
        }
    }

    public EasyPlexMainPlayer() {
        new MutableLiveData();
        this.f58107p0 = new PagedList.Config.Builder().setEnablePlaceholders(true).setPageSize(6).setPrefetchDistance(6).setInitialLoadSizeHint(6).build();
        this.f58108q0 = new PagedList.Config.Builder().setEnablePlaceholders(true).setPageSize(4).setPrefetchDistance(4).setInitialLoadSizeHint(4).build();
    }

    public static void Q(EasyPlexMainPlayer easyPlexMainPlayer) {
        if (easyPlexMainPlayer.isFinishing()) {
            return;
        }
        t8.d.c(easyPlexMainPlayer, easyPlexMainPlayer.getString(R.string.adblockmsg));
    }

    @Override // com.movieblast.ui.player.activities.EasyPlexPlayerActivity
    public final h8.c G() {
        if (this.f58145j.getString(this.f58148o, this.f58149p).equals(this.f58149p)) {
            finishAffinity();
            return null;
        }
        this.G = !this.h.equals("1");
        h8.c cVar = new h8.c(getBaseContext());
        q7.a aVar = (q7.a) K();
        if (aVar == null) {
            return null;
        }
        cVar.f65995b = aVar;
        o7 o7Var = cVar.f65996c;
        if (o7Var != null) {
            o7Var.a(aVar);
            if (Boolean.TRUE.equals(aVar.f73623d.get())) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(500L);
                cVar.f65996c.f75262i.startAnimation(alphaAnimation);
                alphaAnimation.setAnimationListener(new h8.b());
            }
        }
        return cVar;
    }

    @Override // com.movieblast.ui.player.activities.EasyPlexPlayerActivity
    public final void L() {
        super.L();
        k5.a aVar = this.f58155v;
        aVar.E = I(aVar);
        ((q7.a) K()).f73631i0.set(Boolean.valueOf(((q7.a) K()).f73639n0.get() == 1));
    }

    @Override // com.movieblast.ui.player.activities.EasyPlexPlayerActivity
    public final void M() {
        WeakReference<b8.a> weakReference;
        WeakReference<b8.b> weakReference2;
        WeakReference<e8.d> weakReference3;
        v7.b bVar = this.L;
        bVar.f79980b = this.f58151r;
        bVar.f79981c = null;
        s5.i iVar = this.f58150q;
        bVar.e = iVar.R;
        bVar.f79982d = iVar.Z;
        c8.a aVar = this.K;
        aVar.getClass();
        aVar.f7246b = new WeakReference<>(bVar);
        c8.a aVar2 = this.K;
        aVar2.f7249g = this.f58155v;
        aVar2.e = this.O;
        aVar2.f = this.P;
        aVar2.f7247c = new WeakReference<>(this.Q);
        this.f58150q.f75014z.setText(this.f58155v.f68430q);
        v7.a aVar3 = this.R;
        b8.a aVar4 = this.M;
        if (aVar4 != null) {
            aVar3.getClass();
            weakReference = new WeakReference<>(aVar4);
        } else {
            weakReference = null;
        }
        aVar3.f79975a = weakReference;
        v7.a aVar5 = this.R;
        aVar5.getClass();
        aVar5.f79976b = new WeakReference<>(this);
        v7.a aVar6 = this.R;
        aVar6.getClass();
        aVar6.f79977c = new WeakReference<>(this);
        v7.a aVar7 = this.R;
        b8.b bVar2 = this.N;
        if (bVar2 != null) {
            aVar7.getClass();
            weakReference2 = new WeakReference<>(bVar2);
        } else {
            weakReference2 = null;
        }
        aVar7.f79978d = weakReference2;
        v7.a aVar8 = this.R;
        e8.d dVar = this.S;
        if (dVar != null) {
            aVar8.getClass();
            weakReference3 = new WeakReference<>(dVar);
        } else {
            weakReference3 = null;
        }
        aVar8.e = weakReference3;
        c8.a aVar9 = this.K;
        aVar9.f7245a = this.R;
        aVar9.f7248d = new WeakReference<>(getLifecycle());
        g8.b bVar3 = this.T;
        ExoPlayer exoPlayer = this.f58151r;
        bVar3.getClass();
        bVar3.f65298a = new WeakReference<>(exoPlayer);
        g8.b bVar4 = this.T;
        bVar4.getClass();
        bVar4.f65299b = new WeakReference<>(this);
        g8.b bVar5 = this.T;
        bVar5.getClass();
        ArrayList arrayList = new ArrayList();
        WeakReference<EasyPlexPlayerActivity> weakReference4 = bVar5.f65299b;
        (weakReference4 != null ? weakReference4.get() : null).getString(R.string.playback_setting_speed_title);
        arrayList.add(new b.a());
        c8.a aVar10 = this.K;
        if (aVar10.k) {
            x7.c cVar = aVar10.f7250i;
            if (cVar != null) {
                cVar.a(aVar10);
            }
            u.o(this, true, 5000);
        } else {
            aVar10.c(x7.b.f80642r);
        }
        x();
    }

    @Override // com.movieblast.ui.player.activities.EasyPlexPlayerActivity
    public final void N() {
        super.N();
        if (!o3.f()) {
            this.f58150q.Z.loadUrl(AndroidWebViewClient.BLANK_PAGE);
            this.f58150q.Z.clearHistory();
        }
        P();
    }

    @Override // com.movieblast.ui.player.activities.EasyPlexPlayerActivity
    public final void P() {
        ExoPlayer exoPlayer;
        if (!((q7.a) K()).f73640o.get()) {
            ExoPlayer exoPlayer2 = this.f58151r;
            long j10 = C.TIME_UNSET;
            if (exoPlayer2 != null && this.L != null && exoPlayer2.getPlaybackState() != 1) {
                this.f58151r.B();
                this.L.f79983g = ((BasePlayer) this.f58151r).m() ? Math.max(0L, this.f58151r.getCurrentPosition()) : -9223372036854775807L;
            }
            boolean z2 = this.K.f7250i instanceof z7.a;
            if (!((q7.a) K()).W().isEmpty() && !((q7.a) K()).S().isEmpty() && (exoPlayer = this.f58151r) != null && this.L != null && exoPlayer.getPlaybackState() != 1 && this.f58151r.getPlaybackState() != 4) {
                int B = this.f58151r.B();
                int duration = (int) this.f58151r.getDuration();
                if (((BasePlayer) this.f58151r).m()) {
                    j10 = Math.max(0L, this.f58151r.getCurrentPosition());
                }
                int i2 = (int) j10;
                boolean equals = ((q7.a) K()).S().equals("0");
                sm.a aVar = this.F;
                if (equals) {
                    if (this.n.b().u1() == 1) {
                        Resume resume = new Resume(((q7.a) K()).W());
                        this.f58105n0 = resume;
                        resume.E(((q7.a) K()).W());
                        this.f58105n0.A(u.p(getBaseContext()));
                        this.f58105n0.B(Integer.valueOf(duration));
                        this.f58105n0.C(Integer.valueOf(i2));
                        this.f58105n0.H(this.k.c().x().intValue());
                        this.f58105n0.D(Integer.valueOf(B));
                        this.f58105n0.f = String.valueOf(this.n.b().r1() == 1 ? this.k.b().b() : this.k.c().x());
                        j0.q(new ym.a(new o7.i(this, 1)), jn.a.f68260b, aVar);
                    } else {
                        this.W.f74036j.U(this.n.b().f70498a, this.k.c().x().intValue(), ((q7.a) K()).W(), B, i2, duration, u.p(getBaseContext()), this.k.b().b().intValue()).f(jn.a.f68260b).d(qm.b.a()).b(new a());
                    }
                } else if (this.n.b().u1() == 1) {
                    Resume resume2 = new Resume(((q7.a) K()).p());
                    this.f58105n0 = resume2;
                    resume2.E(((q7.a) K()).p());
                    this.f58105n0.A(u.p(getBaseContext()));
                    this.f58105n0.B(Integer.valueOf(duration));
                    this.f58105n0.C(Integer.valueOf(i2));
                    this.f58105n0.H(this.k.c().x().intValue());
                    this.f58105n0.D(Integer.valueOf(B));
                    this.f58105n0.f = String.valueOf(this.n.b().r1() == 1 ? this.k.b().b() : this.k.c().x());
                    j0.q(new ym.a(new androidx.media3.exoplayer.video.e(this, 14)), jn.a.f68260b, aVar);
                } else {
                    this.W.f74036j.U(this.n.b().f70498a, this.k.c().x().intValue(), ((q7.a) K()).p(), B, i2, duration, u.p(getBaseContext()), this.k.b().b().intValue()).f(jn.a.f68260b).d(qm.b.a()).b(new b());
                }
            }
        }
        String str = this.f58106o0;
        if (str == null || str.isEmpty() || this.f58106o0.equals("yes")) {
            return;
        }
        V();
    }

    @SuppressLint({"StaticFieldLeak"})
    public final void R(c5.b bVar, int i2) {
        EasyPlexMainPlayer easyPlexMainPlayer;
        P();
        if (this.f58150q.f75012x.getVisibility() == 0) {
            this.f58150q.f75012x.setVisibility(8);
        }
        String o3 = bVar.e().get(i2).o();
        String D = bVar.e().get(i2).q().get(0).D();
        String str = "S0" + ((q7.a) K()).T() + ExifInterface.LONGITUDE_EAST + bVar.e().get(i2).e() + " : " + bVar.e().get(i2).k();
        String C = bVar.e().get(i2).q().get(0).C();
        int z2 = bVar.e().get(i2).q().get(0).z();
        Integer j10 = i0.j(bVar.e().get(i2));
        int intValue = bVar.e().get(i2).g().intValue();
        int intValue2 = bVar.e().get(i2).n().intValue();
        int q2 = bVar.e().get(i2).q().get(0).q();
        String s10 = bVar.e().get(i2).q().get(0).s();
        String r3 = bVar.e().get(i2).q().get(0).r();
        if (bVar.e().get(i2).q().get(0).F() == 1) {
            if (this.n.b().N0() != null && !m4.b.b(this.n)) {
                i1.b.e = n0.h(this.n, this.J);
            }
            i1.b bVar2 = this.J;
            String str2 = t8.c.k;
            bVar2.getClass();
            i1.b.f66269d = str2;
            i1.b bVar3 = this.J;
            bVar3.f66272b = new j(D, str, o3, j10, bVar, i2, z2, intValue, intValue2, s10, r3, q2);
            bVar3.b(C);
            return;
        }
        String str3 = C;
        if (str3.startsWith(ProxyConfig.MATCH_HTTP)) {
            easyPlexMainPlayer = this;
        } else {
            String concat = DtbConstants.HTTPS.concat(str3);
            easyPlexMainPlayer = this;
            str3 = (easyPlexMainPlayer.n.b().f1() == null || !android.support.v4.media.session.i.s(easyPlexMainPlayer.n, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
        }
        String str4 = str3;
        if (easyPlexMainPlayer.n.b().f1() != null && android.support.v4.media.session.i.s(easyPlexMainPlayer.n, "linkcheck")) {
            a7.i.p(str4);
        }
        k5.a c2 = k5.a.c(((q7.a) K()).W(), null, D, "anime", str, str4, o3, null, j10, ((q7.a) K()).T(), String.valueOf(bVar.e().get(i2).i()), null, bVar.e().get(i2).k(), ((q7.a) K()).T(), Integer.valueOf(i2), String.valueOf(bVar.e().get(i2).i()), ((q7.a) K()).b0(), z2, ((q7.a) K()).t(), ((q7.a) K()).O(), intValue, intValue2, ((q7.a) K()).P(), ((q7.a) K()).U(), Float.parseFloat(bVar.e().get(i2).r()), s10, r3, q2);
        easyPlexMainPlayer.E = c2;
        easyPlexMainPlayer.d0(c2);
    }

    @SuppressLint({"StaticFieldLeak"})
    public final void S(final c5.b bVar, final int i2) {
        EasyPlexMainPlayer easyPlexMainPlayer;
        String checkSecureEnvi;
        P();
        if (this.f58150q.f75012x.getVisibility() == 0) {
            this.f58150q.f75012x.setVisibility(8);
        }
        if (bVar.e().get(i2).o() != null && !bVar.e().get(i2).o().isEmpty()) {
            bVar.e().get(i2).t(this.n.b().W());
        }
        if (bVar.e().get(i2).r() == null && bVar.e().get(i2).l().isEmpty()) {
            bVar.e().get(i2).u(String.valueOf(0));
        }
        if (this.n.b().A1() == 1) {
            String[] strArr = new String[bVar.e().get(i2).q().size()];
            for (int i10 = 0; i10 < bVar.e().get(i2).q().size(); i10++) {
                strArr[i10] = this.n.b().A0() == 1 ? bVar.e().get(i2).q().get(i10).D() + " - " + bVar.e().get(i2).q().get(i10).A() : bVar.e().get(i2).q().get(i10).D();
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.MyAlertDialogTheme);
            builder.setTitle(getString(R.string.select_qualities));
            builder.setCancelable(true);
            builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: o7.j
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    int i12 = EasyPlexMainPlayer.f58091r0;
                    EasyPlexMainPlayer easyPlexMainPlayer2 = EasyPlexMainPlayer.this;
                    easyPlexMainPlayer2.getClass();
                    c5.b bVar2 = bVar;
                    List<h5.a> e2 = bVar2.e();
                    int i13 = i2;
                    String m2 = e2.get(i13).m();
                    String D = bVar2.e().get(i13).q().get(i11).D();
                    String str = "S0" + ((q7.a) easyPlexMainPlayer2.K()).T() + ExifInterface.LONGITUDE_EAST + bVar2.e().get(i13).e() + " : " + bVar2.e().get(i13).k();
                    String C = bVar2.e().get(i13).q().get(i11).C();
                    String valueOf = String.valueOf(bVar2.e().get(i13).i());
                    int z2 = bVar2.e().get(i13).q().get(i11).z();
                    Integer j10 = a6.i0.j(bVar2.e().get(i13));
                    int intValue = bVar2.e().get(i13).g().intValue();
                    int intValue2 = bVar2.e().get(i13).n().intValue();
                    int q2 = bVar2.e().get(0).q().get(i11).q();
                    String s10 = bVar2.e().get(0).q().get(i11).s();
                    String r3 = bVar2.e().get(0).q().get(i11).r();
                    if (bVar2.e().get(i13).q().get(i11).F() == 1) {
                        if (easyPlexMainPlayer2.n.b().N0() != null && !m4.b.b(easyPlexMainPlayer2.n)) {
                            i1.b.e = a6.n0.h(easyPlexMainPlayer2.n, easyPlexMainPlayer2.J);
                        }
                        i1.b bVar3 = easyPlexMainPlayer2.J;
                        String str2 = t8.c.k;
                        bVar3.getClass();
                        i1.b.f66269d = str2;
                        i1.b bVar4 = easyPlexMainPlayer2.J;
                        bVar4.f66272b = easyPlexMainPlayer2.new d(D, str, bVar2, i13, m2, z2, intValue, intValue2, s10, r3, q2);
                        bVar4.b(C);
                        return;
                    }
                    String str3 = C;
                    if (!str3.startsWith(ProxyConfig.MATCH_HTTP)) {
                        String concat = DtbConstants.HTTPS.concat(str3);
                        str3 = (easyPlexMainPlayer2.n.b().f1() == null || !android.support.v4.media.session.i.s(easyPlexMainPlayer2.n, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                    }
                    String str4 = str3;
                    if (easyPlexMainPlayer2.n.b().f1() != null && android.support.v4.media.session.i.s(easyPlexMainPlayer2.n, "linkcheck")) {
                        a7.i.p(str4);
                    }
                    k5.a c2 = k5.a.c(((q7.a) easyPlexMainPlayer2.K()).W(), null, D, "1", str, str4, bVar2.e().get(i13).o(), null, j10, ((q7.a) easyPlexMainPlayer2.K()).T(), String.valueOf(bVar2.e().get(i13).i()), m2, bVar2.e().get(i13).k(), ((q7.a) easyPlexMainPlayer2.K()).T(), Integer.valueOf(i13), String.valueOf(bVar2.e().get(i13).i()), ((q7.a) easyPlexMainPlayer2.K()).b0(), z2, ((q7.a) easyPlexMainPlayer2.K()).t(), ((q7.a) easyPlexMainPlayer2.K()).O(), intValue, intValue2, ((q7.a) easyPlexMainPlayer2.K()).P(), ((q7.a) easyPlexMainPlayer2.K()).U(), Float.parseFloat(bVar2.e().get(i13).r()), s10, r3, q2);
                    easyPlexMainPlayer2.E = c2;
                    easyPlexMainPlayer2.d0(c2);
                    History history = new History(((q7.a) easyPlexMainPlayer2.K()).W(), ((q7.a) easyPlexMainPlayer2.K()).W(), bVar2.e().get(i13).o(), str, "", "");
                    easyPlexMainPlayer2.f58104m0 = history;
                    history.K1(Float.parseFloat(bVar2.e().get(i13).r()));
                    easyPlexMainPlayer2.f58104m0.f57415o0 = ((q7.a) easyPlexMainPlayer2.K()).U();
                    easyPlexMainPlayer2.f58104m0.o1(((q7.a) easyPlexMainPlayer2.K()).O());
                    easyPlexMainPlayer2.f58104m0.A1(str);
                    easyPlexMainPlayer2.f58104m0.F0(bVar2.e().get(i13).o());
                    easyPlexMainPlayer2.f58104m0.A0 = String.valueOf(j10);
                    History history2 = easyPlexMainPlayer2.f58104m0;
                    history2.f57426z0 = m2;
                    history2.f57420t0 = "1";
                    history2.B1(((q7.a) easyPlexMainPlayer2.K()).W());
                    History history3 = easyPlexMainPlayer2.f58104m0;
                    history3.B0 = i13;
                    history3.E0 = valueOf;
                    history3.C0 = bVar2.e().get(i13).k();
                    History history4 = easyPlexMainPlayer2.f58104m0;
                    history4.G0 = valueOf;
                    history4.F0 = ((q7.a) easyPlexMainPlayer2.K()).W();
                    easyPlexMainPlayer2.f58104m0.D0 = ((q7.a) easyPlexMainPlayer2.K()).v();
                    easyPlexMainPlayer2.f58104m0.f57423w0 = ((q7.a) easyPlexMainPlayer2.K()).T();
                    easyPlexMainPlayer2.f58104m0.d1(((q7.a) easyPlexMainPlayer2.K()).t());
                    easyPlexMainPlayer2.f58104m0.p1(((q7.a) easyPlexMainPlayer2.K()).b0().intValue());
                    easyPlexMainPlayer2.F.b(new ym.a(new a7.e(easyPlexMainPlayer2, 14)).d(jn.a.f68260b).a());
                }
            });
            builder.show();
            return;
        }
        String m2 = bVar.e().get(i2).m();
        String D = bVar.e().get(i2).q().get(0).D();
        String str = "S0" + ((q7.a) K()).T() + ExifInterface.LONGITUDE_EAST + bVar.e().get(i2).e() + " : " + bVar.e().get(i2).k();
        String C = bVar.e().get(i2).q().get(0).C();
        String valueOf = String.valueOf(bVar.e().get(i2).i());
        int z2 = bVar.e().get(i2).q().get(0).z();
        Integer j10 = i0.j(bVar.e().get(i2));
        int intValue = bVar.e().get(i2).g().intValue();
        int intValue2 = bVar.e().get(i2).n().intValue();
        int q2 = bVar.e().get(0).q().get(0).q();
        String s10 = bVar.e().get(0).q().get(0).s();
        String r3 = bVar.e().get(0).q().get(0).r();
        if (bVar.e().get(i2).q().get(0).F() == 1) {
            if (this.n.b().N0() != null && !m4.b.b(this.n)) {
                i1.b.e = n0.h(this.n, this.J);
            }
            i1.b bVar2 = this.J;
            String str2 = t8.c.k;
            bVar2.getClass();
            i1.b.f66269d = str2;
            i1.b bVar3 = this.J;
            bVar3.f66272b = new e(D, str, bVar, i2, m2, z2, intValue, intValue2, s10, r3, q2);
            bVar3.b(C);
            return;
        }
        if (C.startsWith(ProxyConfig.MATCH_HTTP)) {
            easyPlexMainPlayer = this;
            checkSecureEnvi = C;
        } else {
            String concat = DtbConstants.HTTPS.concat(C);
            easyPlexMainPlayer = this;
            checkSecureEnvi = (easyPlexMainPlayer.n.b().f1() == null || !android.support.v4.media.session.i.s(easyPlexMainPlayer.n, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
        }
        if (easyPlexMainPlayer.n.b().f1() != null && android.support.v4.media.session.i.s(easyPlexMainPlayer.n, "linkcheck")) {
            a7.i.p(checkSecureEnvi);
        }
        k5.a c2 = k5.a.c(((q7.a) K()).W(), null, D, "1", str, checkSecureEnvi, bVar.e().get(i2).o(), null, j10, ((q7.a) K()).T(), String.valueOf(bVar.e().get(i2).i()), m2, bVar.e().get(i2).k(), ((q7.a) K()).T(), Integer.valueOf(i2), String.valueOf(bVar.e().get(i2).i()), ((q7.a) K()).b0(), z2, ((q7.a) K()).t(), ((q7.a) K()).O(), intValue, intValue2, ((q7.a) K()).P(), ((q7.a) K()).U(), Float.parseFloat(bVar.e().get(i2).r()), s10, r3, q2);
        easyPlexMainPlayer.E = c2;
        easyPlexMainPlayer.d0(c2);
        History history = new History(((q7.a) K()).W(), ((q7.a) K()).W(), bVar.e().get(i2).o(), str, "", "");
        easyPlexMainPlayer.f58104m0 = history;
        history.K1(Float.parseFloat(bVar.e().get(i2).r()));
        easyPlexMainPlayer.f58104m0.f57415o0 = ((q7.a) K()).U();
        easyPlexMainPlayer.f58104m0.o1(((q7.a) K()).O());
        easyPlexMainPlayer.f58104m0.A1(str);
        easyPlexMainPlayer.f58104m0.F0(bVar.e().get(i2).o());
        easyPlexMainPlayer.f58104m0.A0 = String.valueOf(j10);
        History history2 = easyPlexMainPlayer.f58104m0;
        history2.f57426z0 = m2;
        history2.f57420t0 = "1";
        history2.B1(((q7.a) K()).W());
        History history3 = easyPlexMainPlayer.f58104m0;
        history3.B0 = i2;
        history3.E0 = valueOf;
        history3.C0 = bVar.e().get(i2).k();
        History history4 = easyPlexMainPlayer.f58104m0;
        history4.G0 = valueOf;
        history4.F0 = ((q7.a) K()).W();
        easyPlexMainPlayer.f58104m0.D0 = ((q7.a) K()).v();
        easyPlexMainPlayer.f58104m0.f57423w0 = ((q7.a) K()).T();
        easyPlexMainPlayer.f58104m0.d1(((q7.a) K()).t());
        easyPlexMainPlayer.f58104m0.p1(((q7.a) K()).b0().intValue());
        easyPlexMainPlayer.F.b(new ym.a(new o7.f(easyPlexMainPlayer)).d(jn.a.f68260b).a());
    }

    public final void T() {
        String S = ((q7.a) K()).S();
        boolean equals = "0".equals(S);
        sm.a aVar = this.F;
        if (equals) {
            History history = new History(((q7.a) K()).W(), ((q7.a) K()).W(), ((q7.a) K()).O(), ((q7.a) K()).H(), String.valueOf(((q7.a) K()).Q()), null);
            this.f58104m0 = history;
            history.f57420t0 = "0";
            history.o1(((q7.a) K()).O());
            this.f58104m0.f57422v0 = ((q7.a) K()).t();
            this.f58104m0.p1(((q7.a) K()).b0().intValue());
            this.f58104m0.O1(this.k.c().x().intValue());
            this.f58104m0.G1((this.n.b().r1() == 1 ? this.k.b().b() : this.k.c().x()).intValue());
            this.f58104m0.f57409i0 = this.f58146l.a().e();
            j0.q(new ym.a(new o7.i(this, 0)), jn.a.f68260b, aVar);
            return;
        }
        if ("1".equals(S)) {
            History history2 = new History(((q7.a) K()).W(), ((q7.a) K()).W(), String.valueOf(((q7.a) K()).Q()), ((q7.a) K()).H(), String.valueOf(((q7.a) K()).Q()), String.valueOf(((q7.a) K()).X()));
            this.f58104m0 = history2;
            history2.A0 = ((q7.a) K()).M();
            this.f58104m0.f57426z0 = ((q7.a) K()).x();
            this.f58104m0.B0 = ((q7.a) K()).s();
            History history3 = this.f58104m0;
            history3.f57420t0 = "1";
            history3.o1(((q7.a) K()).O());
            this.f58104m0.E0 = ((q7.a) K()).M();
            this.f58104m0.C0 = ((q7.a) K()).N();
            this.f58104m0.G0 = ((q7.a) K()).p();
            this.f58104m0.F0 = ((q7.a) K()).W();
            this.f58104m0.D0 = ((q7.a) K()).Z.get();
            this.f58104m0.f57426z0 = ((q7.a) K()).T();
            this.f58104m0.f57423w0 = ((q7.a) K()).x();
            this.f58104m0.d1(((q7.a) K()).t());
            this.f58104m0.f57415o0 = ((q7.a) K()).U();
            this.f58104m0.p1(((q7.a) K()).b0().intValue());
            this.f58104m0.O1(this.k.c().x().intValue());
            this.f58104m0.G1((this.n.b().r1() == 1 ? this.k.b().b() : this.k.c().x()).intValue());
            this.f58104m0.f57409i0 = this.f58146l.a().e();
            j0.q(new ym.a(new a7.b(this, 22)), jn.a.f68260b, aVar);
            return;
        }
        if ("anime".equals(S)) {
            History history4 = new History(((q7.a) K()).W(), ((q7.a) K()).W(), String.valueOf(((q7.a) K()).Q()), ((q7.a) K()).H(), String.valueOf(((q7.a) K()).Q()), String.valueOf(((q7.a) K()).X()));
            this.f58104m0 = history4;
            history4.A0 = ((q7.a) K()).M();
            this.f58104m0.f57426z0 = ((q7.a) K()).x();
            this.f58104m0.B0 = ((q7.a) K()).s();
            History history5 = this.f58104m0;
            history5.f57420t0 = "anime";
            history5.o1(((q7.a) K()).O());
            this.f58104m0.E0 = String.valueOf(((q7.a) K()).M());
            this.f58104m0.C0 = ((q7.a) K()).N();
            this.f58104m0.G0 = String.valueOf(((q7.a) K()).p());
            this.f58104m0.F0 = ((q7.a) K()).W();
            this.f58104m0.D0 = ((q7.a) K()).Z.get();
            this.f58104m0.f57426z0 = ((q7.a) K()).T();
            this.f58104m0.f57415o0 = ((q7.a) K()).U();
            this.f58104m0.f57423w0 = ((q7.a) K()).x();
            this.f58104m0.d1(((q7.a) K()).t());
            this.f58104m0.p1(((q7.a) K()).b0().intValue());
            this.f58104m0.O1(this.k.c().x().intValue());
            this.f58104m0.G1((this.n.b().r1() == 1 ? this.k.b().b() : this.k.c().x()).intValue());
            this.f58104m0.f57409i0 = this.f58146l.a().e();
            j0.q(new ym.a(new bf.a(this, 13)), jn.a.f68260b, aVar);
        }
    }

    public final void U() {
        if (this.n.b().u1() == 1) {
            m mVar = this.W;
            mVar.f74035i.c(Integer.parseInt(((q7.a) K()).p())).observe(this, new o7.l(this, 0));
        } else {
            if (this.n.b().r1() != 1 || this.k.b().b() == null) {
                m mVar2 = this.W;
                mVar2.f74036j.p1(((q7.a) K()).p(), this.n.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new f());
                return;
            }
            m mVar3 = this.W;
            mVar3.f74036j.E(((q7.a) K()).p(), this.k.b().b().intValue(), this.n.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new c());
        }
    }

    public final void V() {
        String S = ((q7.a) K()).S();
        boolean equals = "0".equals(S);
        sm.a aVar = this.F;
        if (equals) {
            this.f58104m0 = new History(((q7.a) K()).W(), ((q7.a) K()).W(), String.valueOf(((q7.a) K()).Q()), ((q7.a) K()).H(), String.valueOf(((q7.a) K()).Q()), "");
            if (this.k.b().b() != null) {
                this.f58104m0.f57410j0 = String.valueOf(this.k.b().b());
            }
            this.f58104m0.O1(this.k.c().x().intValue());
            this.f58104m0.G1((this.n.b().r1() == 1 ? this.k.b().b() : this.k.c().x()).intValue());
            this.f58104m0.f57409i0 = this.f58146l.a().e();
            this.f58104m0.B1(((q7.a) K()).W());
            History history = this.f58104m0;
            history.f57420t0 = "0";
            history.o1(String.valueOf(((q7.a) K()).Q()));
            this.f58104m0.f57422v0 = ((q7.a) K()).t();
            this.f58104m0.p1(((q7.a) K()).b0().intValue());
            this.f58104m0.Z0(Integer.valueOf(((q7.a) K()).f73639n0.get()));
            this.f58104m0.v1(Integer.valueOf(((q7.a) K()).f73641o0.get()));
            this.f58104m0.f57425y0 = ((q7.a) K()).P();
            this.f58104m0.K1(((q7.a) K()).f73642p.get());
            this.f58104m0.f57425y0 = ((q7.a) K()).P();
            j0.q(new ym.a(new androidx.paging.g(this, 9)), jn.a.f68260b, aVar);
            return;
        }
        if ("1".equals(S) || "anime".equals(S)) {
            this.f58104m0 = new History(((q7.a) K()).W(), ((q7.a) K()).W(), String.valueOf(((q7.a) K()).Q()), ((q7.a) K()).H(), String.valueOf(((q7.a) K()).Q()), String.valueOf(((q7.a) K()).X()));
            if (this.k.b().b() != null) {
                this.f58104m0.f57410j0 = String.valueOf(this.k.b().b());
            }
            this.f58104m0.O1(this.k.c().x().intValue());
            this.f58104m0.G1((this.n.b().r1() == 1 ? this.k.b().b() : this.k.c().x()).intValue());
            this.f58104m0.f57409i0 = this.f58146l.a().e();
            this.f58104m0.K1(((q7.a) K()).f73642p.get());
            this.f58104m0.f57415o0 = ((q7.a) K()).U();
            this.f58104m0.o1(String.valueOf(((q7.a) K()).Q()));
            this.f58104m0.A1(((q7.a) K()).H());
            this.f58104m0.A0 = ((q7.a) K()).M();
            this.f58104m0.f57426z0 = ((q7.a) K()).x();
            History history2 = this.f58104m0;
            history2.f57420t0 = S;
            history2.B1(((q7.a) K()).W());
            this.f58104m0.E0 = ((q7.a) K()).M();
            this.f58104m0.C0 = ((q7.a) K()).N();
            this.f58104m0.G0 = ((q7.a) K()).M();
            this.f58104m0.F0 = ((q7.a) K()).W();
            this.f58104m0.D0 = ((q7.a) K()).Z.get();
            this.f58104m0.f57423w0 = ((q7.a) K()).x();
            this.f58104m0.d1(((q7.a) K()).t());
            this.f58104m0.p1(((q7.a) K()).b0().intValue());
            j0.q(new ym.a(new androidx.paging.h(this, 11)), jn.a.f68260b, aVar);
        }
    }

    public final void W() {
        if (this.n.b().u1() == 1) {
            m mVar = this.W;
            mVar.f74035i.c(Integer.parseInt(((q7.a) K()).W())).observe(this, new b6.e(this, 4));
        } else {
            m mVar2 = this.W;
            mVar2.f74036j.p1(((q7.a) K()).W(), this.n.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new l());
        }
    }

    public final void X() {
        this.f58150q.f75010v.setVisibility(0);
        this.f58150q.f74998g.setOnClickListener(new c2(this, 10));
        if ("0".equals(((q7.a) K()).S())) {
            this.f58143g.a(((q7.a) K()).W(), this.n.b().f70498a);
            this.f58143g.f58567d.observe(this, new r1(this, 9));
            return;
        }
        if ("1".equals(((q7.a) K()).S())) {
            PlayerViewModel playerViewModel = this.f58143g;
            an.b f2 = m0.f(playerViewModel.f58564a.f74036j.E0(((q7.a) K()).p(), this.n.b().f70498a).f(jn.a.f68260b));
            MutableLiveData<o5.a> mutableLiveData = playerViewModel.e;
            Objects.requireNonNull(mutableLiveData);
            xm.f fVar = new xm.f(new r8.a(mutableLiveData, 1), new androidx.fragment.app.k(playerViewModel, 10));
            f2.b(fVar);
            playerViewModel.f58566c.b(fVar);
            this.f58143g.e.observe(this, new t(this, 4));
            return;
        }
        if ("anime".equals(((q7.a) K()).S())) {
            PlayerViewModel playerViewModel2 = this.f58143g;
            an.b f10 = m0.f(playerViewModel2.f58564a.f74036j.Y(((q7.a) K()).p(), this.n.b().f70498a).f(jn.a.f68260b));
            MutableLiveData<o5.a> mutableLiveData2 = playerViewModel2.e;
            Objects.requireNonNull(mutableLiveData2);
            xm.f fVar2 = new xm.f(new r8.a(mutableLiveData2, 1), new androidx.fragment.app.k(playerViewModel2, 10));
            f10.b(fVar2);
            playerViewModel2.f58566c.b(fVar2);
            this.f58143g.e.observe(this, new com.movieblast.ui.streaming.l(this, 4));
            return;
        }
        if ("streaming".equals(((q7.a) K()).S()) && this.n.b().b1() == 1) {
            PlayerViewModel playerViewModel3 = this.f58143g;
            an.b f11 = m0.f(playerViewModel3.f58564a.f74036j.G(((q7.a) K()).W(), this.n.b().f70498a).f(jn.a.f68260b));
            MutableLiveData<Media> mutableLiveData3 = playerViewModel3.f58567d;
            Objects.requireNonNull(mutableLiveData3);
            xm.f fVar3 = new xm.f(new r8.a(mutableLiveData3, 0), new androidx.fragment.app.k(playerViewModel3, 10));
            f11.b(fVar3);
            playerViewModel3.f58566c.b(fVar3);
            this.f58143g.f58567d.observe(this, new a4(this, 4));
        }
    }

    public final void Y() {
        if (this.n.b().u1() == 1) {
            m mVar = this.W;
            mVar.f74035i.c(Integer.parseInt(((q7.a) K()).p())).observe(this, new b7.d(this, 5));
        } else {
            m mVar2 = this.W;
            mVar2.f74036j.p1(((q7.a) K()).p(), this.n.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new i());
        }
    }

    public final void Z(c5.b bVar, int i2) {
        if (isFinishing()) {
            return;
        }
        String X = this.n.b().X();
        if (getString(R.string.unityads).equals(X)) {
            if (this.n.b().P1() == null) {
                u.a(this, getString(R.string.rewards_ads_not_ready));
                return;
            }
            UnityAds.load(this.n.b().P1(), new com.movieblast.ui.player.activities.a(this, bVar, i2));
            if (this.n.b().f1() == null || android.support.v4.media.session.i.s(this.n, "adblocker")) {
                Toast.makeText(this, "Loading ad, please wait...", 1).show();
                return;
            }
            x5.b.c(this);
            if (((q7.a) K()).S().equals("1")) {
                S(bVar, i2);
                return;
            } else {
                R(bVar, i2);
                return;
            }
        }
        if (getString(R.string.applovin).equals(X)) {
            if (this.n.b().D() == null || this.n.b().D().isEmpty()) {
                return;
            }
            this.D.showAd();
            this.D.setListener(new p(this, bVar, i2));
            return;
        }
        if (getString(R.string.vungle).equals(X)) {
            Vungle.loadAd(this.n.b().e2(), new com.movieblast.ui.player.activities.b(this, bVar, i2));
            return;
        }
        if (!getString(R.string.ironsource).equals(X)) {
            if (getString(R.string.admob).equals(X)) {
                InterstitialAd.load(this, this.n.b().o(), new AdRequest.Builder().build(), new o7.t(this, bVar, i2));
                return;
            } else {
                if (getString(R.string.appodeal).equals(X)) {
                    Appodeal.show(this, 3);
                    Appodeal.setInterstitialCallbacks(new r(this, bVar, i2));
                    return;
                }
                return;
            }
        }
        LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(this.n.b().V0());
        levelPlayInterstitialAd.setListener(new o7.q(this, levelPlayInterstitialAd, bVar, i2));
        levelPlayInterstitialAd.loadAd();
        if (this.n.b().f1() == null || android.support.v4.media.session.i.s(this.n, "adblocker")) {
            Toast.makeText(this, "Loading ad, please wait...", 1).show();
            return;
        }
        x5.b.c(this);
        if (((q7.a) K()).S().equals("1")) {
            S(bVar, i2);
        } else {
            R(bVar, i2);
        }
    }

    public final void a0() {
        this.f58150q.f75006r.setVisibility(8);
    }

    @Override // e8.b
    public final void b() {
        this.f58150q.f75009u.setVisibility(0);
        this.f58150q.f74999i.setOnClickListener(new o7.g(this, 0));
        this.f58150q.f75013y.setOnClickListener(new com.applovin.impl.mediation.debugger.ui.testmode.c(this, 11));
        PlayerViewModel playerViewModel = this.f58143g;
        m mVar = playerViewModel.f58564a;
        an.b f2 = m0.f(mVar.f74036j.q(mVar.f74038m.b().f70498a).f(jn.a.f68260b));
        MutableLiveData<GenresByID> mutableLiveData = playerViewModel.f58568g;
        Objects.requireNonNull(mutableLiveData);
        xm.f fVar = new xm.f(new r8.e(mutableLiveData, 0), new androidx.fragment.app.k(playerViewModel, 10));
        f2.b(fVar);
        playerViewModel.f58566c.b(fVar);
        this.f58143g.f58568g.observe(this, new p1(this, 9));
    }

    public final void b0() {
        this.f58150q.f75010v.setVisibility(8);
    }

    @Override // com.movieblast.ui.player.activities.EasyPlexPlayerActivity, com.google.android.exoplayer2.source.ads.AdsLoader.EventListener
    public final void c(AdPlaybackState adPlaybackState) {
    }

    public final void c0() {
        this.f58150q.f75011w.setVisibility(8);
        new Dialog(this).dismiss();
    }

    @Override // e8.b
    public final void d() {
        if (this.f58145j.getString(this.f58148o, this.f58149p).equals(this.f58149p)) {
            finishAffinity();
            return;
        }
        if (((q7.a) K()).S().equals("1")) {
            m mVar = this.W;
            m0.f(mVar.f74036j.F0(((q7.a) K()).e0(), this.n.b().f70498a).f(jn.a.f68260b)).b(new g());
            return;
        }
        if (((q7.a) K()).S().equals("anime")) {
            m mVar2 = this.W;
            m0.f(mVar2.f74036j.w0(((q7.a) K()).e0(), this.n.b().f70498a).f(jn.a.f68260b)).b(new h());
        }
    }

    public final void d0(k5.a aVar) {
        ExoPlayer exoPlayer;
        DefaultDataSource.Factory H = H();
        this.f58157x = H;
        DefaultMediaSourceFactory defaultMediaSourceFactory = new DefaultMediaSourceFactory(H);
        defaultMediaSourceFactory.f30903c = new o7.f(this);
        defaultMediaSourceFactory.f30904d = this.f58150q.R;
        this.f58158y = defaultMediaSourceFactory;
        aVar.E = I(aVar);
        c8.a aVar2 = this.K;
        aVar2.f7249g = aVar;
        v7.b a10 = aVar2.a();
        if (a10 != null && (exoPlayer = a10.f79980b) != null) {
            exoPlayer.stop();
            exoPlayer.setPlayWhenReady(false);
            aVar2.f7250i = null;
            a10.f79983g = C.TIME_UNSET;
            exoPlayer.q(aVar2.f7249g.E, true);
            exoPlayer.prepare();
            aVar2.c(x7.b.f80642r);
        }
        ObservableField<Boolean> observableField = ((q7.a) K()).f73643p0;
        Boolean bool = Boolean.TRUE;
        observableField.set(bool);
        ((q7.a) K()).n.set(EasyPlexApp.f57356g.getString(R.string.speed_normal));
        if (bool.equals(((q7.a) K()).f73622c0.get())) {
            ((q7.a) K()).j0(getString(R.string.player_substitles));
        }
        String S = ((q7.a) K()).S();
        if ("0".equals(S)) {
            W();
        } else if ("1".equals(S)) {
            Y();
        } else if ("anime".equals(S)) {
            U();
        }
        ((q7.a) K()).f73631i0.set(Boolean.valueOf(((q7.a) K()).f73639n0.get() == 1));
        V();
    }

    @Override // e8.b
    public final void e(String str) {
        if (str.equals("0") || str.equals("1") || (str.equals("anime") && !((q7.a) K()).a0())) {
            this.f58150q.A.setVisibility(0);
        } else {
            this.f58150q.A.setVisibility(8);
        }
    }

    public final void e0(k5.a aVar) {
        ExoPlayer exoPlayer;
        DefaultDataSource.Factory H = H();
        this.f58157x = H;
        DefaultMediaSourceFactory defaultMediaSourceFactory = new DefaultMediaSourceFactory(H);
        defaultMediaSourceFactory.f30903c = new o7.f(this);
        defaultMediaSourceFactory.f30904d = this.f58150q.R;
        this.f58158y = defaultMediaSourceFactory;
        aVar.E = I(aVar);
        c8.a aVar2 = this.K;
        aVar2.f7249g = aVar;
        v7.b a10 = aVar2.a();
        if (a10 != null && (exoPlayer = a10.f79980b) != null) {
            exoPlayer.stop();
            exoPlayer.setPlayWhenReady(false);
            aVar2.f7250i = null;
            exoPlayer.q(aVar2.f7249g.E, false);
            exoPlayer.prepare();
            aVar2.c(x7.b.f80642r);
        }
        ObservableField<Boolean> observableField = ((q7.a) K()).f73643p0;
        Boolean bool = Boolean.TRUE;
        observableField.set(bool);
        ((q7.a) K()).n.set(EasyPlexApp.f57356g.getString(R.string.speed_normal));
        if (bool.equals(((q7.a) K()).f73622c0.get())) {
            ((q7.a) K()).j0(getString(R.string.player_substitles));
        }
        String S = ((q7.a) K()).S();
        if ("0".equals(S)) {
            W();
        } else if ("1".equals(S)) {
            Y();
        } else if ("anime".equals(S)) {
            U();
        }
        ((q7.a) K()).f73631i0.set(Boolean.valueOf(((q7.a) K()).f73639n0.get() == 1));
        V();
    }

    @Override // e8.b
    @SuppressLint({"NonConstantResourceId", "ObsoleteSdkInt", "TimberArgCount"})
    public final void f() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = displayMetrics.heightPixels;
        BottomSheetBehavior bottomSheetBehavior = this.f58101j0;
        if (bottomSheetBehavior.N == 3) {
            bottomSheetBehavior.f(4);
        }
        View inflate = getLayoutInflater().inflate(R.layout.bottom_actions_player, (ViewGroup) null);
        inflate.setBackgroundColor(ContextCompat.getColor(this, R.color.grey_1200));
        if (this.n.b().Y1() == 0) {
            inflate.findViewById(R.id.bottom_external_players).setVisibility(8);
        } else {
            inflate.findViewById(R.id.bottom_external_players).setVisibility(0);
        }
        inflate.findViewById(R.id.bottom_servers).setOnClickListener(new androidx.mediarouter.app.a(this, 5));
        inflate.findViewById(R.id.bottom_audio).setOnClickListener(new i7.f(this, 3));
        int i10 = 0;
        inflate.findViewById(R.id.bottom_external_players).setOnClickListener(new o7.b(this, i10));
        inflate.findViewById(R.id.bottom_refresh).setOnClickListener(new o7.c(this, i10));
        inflate.findViewById(R.id.bottom_playbackspeed).setOnClickListener(new o7.d(this, i10));
        this.f58102k0 = new BottomSheetDialog(this, R.style.MyBottomSheetDialogTheme);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(this.f58102k0.getWindow().getAttributes());
        layoutParams.height = -2;
        this.f58102k0.setContentView(inflate, layoutParams);
        this.f58102k0.getWindow().addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        BottomSheetDialog bottomSheetDialog = this.f58102k0;
        if (bottomSheetDialog.f37051b == null) {
            bottomSheetDialog.b();
        }
        bottomSheetDialog.f37051b.u(i2, true);
        BottomSheetDialog bottomSheetDialog2 = this.f58102k0;
        if (bottomSheetDialog2.f37051b == null) {
            bottomSheetDialog2.b();
        }
        bottomSheetDialog2.f37051b.s(true);
        if (!isFinishing()) {
            this.f58102k0.show();
        }
        this.f58102k0.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o7.e
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                EasyPlexMainPlayer.this.f58102k0 = null;
            }
        });
    }

    @Override // e8.b
    public final void g() {
        ((BasePlayer) this.f58151r).seekTo(0L);
    }

    @Override // e8.b
    public final void h() {
        T();
        P();
        String S = ((q7.a) K()).S();
        if ("0".equals(S)) {
            this.f58150q.B.setOnClickListener(new d7.b(this, 7));
            this.f58150q.f75006r.setVisibility(0);
            this.f58150q.f.setOnClickListener(new com.movieblast.ui.search.a(this, 6));
            this.W.b().f(jn.a.f68260b).d(qm.b.a()).b(new a0(this));
            return;
        }
        if ("1".equals(S)) {
            T();
            P();
            this.f58150q.M.setOnClickListener(new a6.e(this, 11));
            this.f58150q.f75008t.setVisibility(0);
            this.f58150q.h.setOnClickListener(new o7.d(this, 1));
            this.W.b().f(jn.a.f68260b).d(qm.b.a()).b(new w(this));
            return;
        }
        if ("anime".equals(S)) {
            T();
            P();
            this.f58150q.M.setOnClickListener(new androidx.navigation.b(this, 9));
            this.f58150q.f75008t.setVisibility(0);
            this.f58150q.h.setOnClickListener(new o7.h(this, 0));
            this.W.b().f(jn.a.f68260b).d(qm.b.a()).b(new x(this));
        }
    }

    @Override // e8.b
    public final void i() {
        this.f58150q.k.setText((CharSequence) null);
    }

    @Override // e8.a
    public final void j(@Nullable v5.c cVar) {
        for (k5.a aVar : cVar.f79892a) {
            aVar.E = I(aVar);
        }
    }

    @Override // e8.b
    public final void k(k5.a aVar) {
        if (aVar == null) {
            throw new AssertionError();
        }
    }

    @Override // e8.b
    public final void l() {
        T();
        P();
        int i2 = 1;
        this.f58150q.f75004p.setOnClickListener(new o7.b(this, i2));
        this.f58150q.f75007s.setVisibility(0);
        this.f58150q.f74996d.setOnClickListener(new o7.c(this, i2));
        if (((q7.a) K()).S().equals("1")) {
            this.W.c(((q7.a) K()).W()).f(jn.a.f68260b).d(qm.b.a()).b(new v(this));
            return;
        }
        PlayerViewModel playerViewModel = this.f58143g;
        an.b f2 = m0.f(playerViewModel.f58565b.a(((q7.a) K()).W()).f(jn.a.f68260b));
        MutableLiveData<Media> mutableLiveData = playerViewModel.f58567d;
        Objects.requireNonNull(mutableLiveData);
        xm.f fVar = new xm.f(new r8.a(mutableLiveData, 0), new androidx.fragment.app.k(playerViewModel, 10));
        f2.b(fVar);
        playerViewModel.f58566c.b(fVar);
        this.f58143g.f58567d.observe(this, new g0(this, 7));
    }

    @Override // e8.b
    public final void n() {
        if (this.f58145j.getString(this.f58148o, this.f58149p).equals(this.f58149p)) {
            finishAffinity();
            return;
        }
        if (this.n.b().b0().equals("Opensubs")) {
            if (((q7.a) K()).S().equals("0")) {
                m mVar = this.W;
                mVar.f74037l.n(((q7.a) K()).t()).f(jn.a.f68260b).d(qm.b.a()).b(new e0(this));
                return;
            } else {
                m mVar2 = this.W;
                mVar2.f74037l.n1(((q7.a) K()).M(), ((q7.a) K()).t(), ((q7.a) K()).T()).f(jn.a.f68260b).d(qm.b.a()).b(new o7.h0(this));
                return;
            }
        }
        if (this.n.b().g1() == 1) {
            m mVar3 = this.W;
            mVar3.f74037l.n(((q7.a) K()).t()).f(jn.a.f68260b).d(qm.b.a()).b(new o7.m(this));
            return;
        }
        this.f58150q.f75011w.setVisibility(0);
        this.f58150q.f75000j.setOnClickListener(new o7.h(this, 1));
        String S = ((q7.a) K()).S();
        if ("0".equals(S)) {
            this.f58143g.a(((q7.a) K()).W(), this.n.b().f70498a);
            final int i2 = 1;
            this.f58143g.f58567d.observe(this, new Observer(this) { // from class: o7.a

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ EasyPlexMainPlayer f70999c;

                {
                    this.f70999c = this;
                }

                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    EasyPlexMainPlayer easyPlexMainPlayer = this.f70999c;
                    switch (i2) {
                        case 0:
                            int i10 = EasyPlexMainPlayer.f58091r0;
                            easyPlexMainPlayer.getClass();
                            List<p5.c> E = ((h5.b) obj).E();
                            w2 w2Var = easyPlexMainPlayer.f58096e0;
                            EasyPlexMainPlayer easyPlexMainPlayer2 = easyPlexMainPlayer.f58100i0;
                            w2Var.f73172i = E;
                            w2Var.notifyDataSetChanged();
                            w2Var.k = easyPlexMainPlayer2;
                            w2Var.f73173j = easyPlexMainPlayer;
                            break;
                        default:
                            int i11 = EasyPlexMainPlayer.f58091r0;
                            easyPlexMainPlayer.getClass();
                            List<p5.c> k02 = ((Media) obj).k0();
                            w2 w2Var2 = easyPlexMainPlayer.f58096e0;
                            EasyPlexMainPlayer easyPlexMainPlayer3 = easyPlexMainPlayer.f58100i0;
                            w2Var2.f73172i = k02;
                            w2Var2.notifyDataSetChanged();
                            w2Var2.k = easyPlexMainPlayer3;
                            w2Var2.f73173j = easyPlexMainPlayer;
                            break;
                    }
                }
            });
            return;
        }
        if ("1".equals(S)) {
            PlayerViewModel playerViewModel = this.f58143g;
            an.b f2 = m0.f(playerViewModel.f58564a.f74036j.u0(((q7.a) K()).p(), this.n.b().f70498a).f(jn.a.f68260b));
            MutableLiveData<h5.b> mutableLiveData = playerViewModel.f;
            Objects.requireNonNull(mutableLiveData);
            xm.f fVar = new xm.f(new r8.g(mutableLiveData, 1), new androidx.fragment.app.k(playerViewModel, 10));
            f2.b(fVar);
            playerViewModel.f58566c.b(fVar);
            this.f58143g.f.observe(this, new o7.l(this, 1));
            return;
        }
        if ("anime".equals(S)) {
            PlayerViewModel playerViewModel2 = this.f58143g;
            an.b f10 = m0.f(playerViewModel2.f58564a.f74036j.h(((q7.a) K()).p(), this.n.b().f70498a).f(jn.a.f68260b));
            MutableLiveData<h5.b> mutableLiveData2 = playerViewModel2.f;
            Objects.requireNonNull(mutableLiveData2);
            xm.f fVar2 = new xm.f(new r8.g(mutableLiveData2, 1), new androidx.fragment.app.k(playerViewModel2, 10));
            f10.b(fVar2);
            playerViewModel2.f58566c.b(fVar2);
            final int i10 = 0;
            this.f58143g.f.observe(this, new Observer(this) { // from class: o7.a

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ EasyPlexMainPlayer f70999c;

                {
                    this.f70999c = this;
                }

                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    EasyPlexMainPlayer easyPlexMainPlayer = this.f70999c;
                    switch (i10) {
                        case 0:
                            int i102 = EasyPlexMainPlayer.f58091r0;
                            easyPlexMainPlayer.getClass();
                            List<p5.c> E = ((h5.b) obj).E();
                            w2 w2Var = easyPlexMainPlayer.f58096e0;
                            EasyPlexMainPlayer easyPlexMainPlayer2 = easyPlexMainPlayer.f58100i0;
                            w2Var.f73172i = E;
                            w2Var.notifyDataSetChanged();
                            w2Var.k = easyPlexMainPlayer2;
                            w2Var.f73173j = easyPlexMainPlayer;
                            break;
                        default:
                            int i11 = EasyPlexMainPlayer.f58091r0;
                            easyPlexMainPlayer.getClass();
                            List<p5.c> k02 = ((Media) obj).k0();
                            w2 w2Var2 = easyPlexMainPlayer.f58096e0;
                            EasyPlexMainPlayer easyPlexMainPlayer3 = easyPlexMainPlayer.f58100i0;
                            w2Var2.f73172i = k02;
                            w2Var2.notifyDataSetChanged();
                            w2Var2.k = easyPlexMainPlayer3;
                            w2Var2.f73173j = easyPlexMainPlayer;
                            break;
                    }
                }
            });
        }
    }

    @Override // e8.b
    public final void o(boolean z2) {
        if (z2) {
            this.V.putBoolean("autoplay_check", true).apply();
            Toast.makeText(this, getString(R.string.autoplay_on), 0).show();
        } else {
            this.V.putBoolean("autoplay_check", false).apply();
            Toast.makeText(this, getString(R.string.autoplay_off), 0).show();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        WebBackForwardList copyBackForwardList;
        WebHistoryItem itemAtIndex;
        String url;
        super.onBackPressed();
        V();
        this.J = null;
        g8.b bVar = this.T;
        if (bVar != null) {
            AlertDialog alertDialog = bVar.f65300c;
            if (alertDialog != null) {
                alertDialog.dismiss();
                bVar.f65300c = null;
            }
            bVar.f65298a = null;
            bVar.f65299b = null;
            this.T = null;
        }
        c8.a aVar = this.K;
        if (aVar != null) {
            WeakReference<v7.b> weakReference = aVar.f7246b;
            if (weakReference != null) {
                v7.b bVar2 = weakReference.get();
                if (bVar2 != null) {
                    try {
                        bVar2.e = null;
                        bVar2.f79982d = null;
                        bVar2.f79980b = null;
                        bVar2.f79981c = null;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                aVar.f7246b.clear();
                aVar.f7246b = null;
            }
            aVar.f7245a = null;
            WeakReference<y7.a> weakReference2 = aVar.f7247c;
            if (weakReference2 != null) {
                weakReference2.clear();
                aVar.f7247c = null;
            }
            WeakReference<Lifecycle> weakReference3 = aVar.f7248d;
            if (weakReference3 != null) {
                weakReference3.clear();
                aVar.f7248d = null;
            }
            aVar.e = null;
            aVar.f = null;
            aVar.f7249g = null;
            aVar.h = null;
            aVar.f7250i = null;
            aVar.k = false;
        }
        this.R = null;
        this.Z = null;
        this.Y = null;
        this.f58092a0 = null;
        this.f58093b0 = null;
        this.f58094c0 = null;
        this.f58095d0 = null;
        this.f58096e0 = null;
        this.f58097f0 = null;
        this.f58098g0 = null;
        this.f58100i0 = null;
        this.f58101j0 = null;
        BottomSheetDialog bottomSheetDialog = this.f58102k0;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.cancel();
            this.f58102k0 = null;
        }
        this.F.d();
        if (this.I != null) {
            this.I = null;
        }
        this.f58150q.f74991a0.clearHistory();
        ImaAdsLoader imaAdsLoader = this.f58156w;
        if (imaAdsLoader != null) {
            imaAdsLoader.g();
            this.f58156w = null;
        }
        ImaAdsLoader imaAdsLoader2 = this.f58156w;
        if (imaAdsLoader2 != null) {
            imaAdsLoader2.g();
            this.f58156w = null;
        }
        c8.a aVar2 = this.K;
        if (aVar2 != null && (aVar2.f7250i instanceof z7.i) && this.f58150q.Z.canGoBack()) {
            WebView webView = this.f58150q.Z;
            if (webView != null && (copyBackForwardList = webView.copyBackForwardList()) != null && (itemAtIndex = copyBackForwardList.getItemAtIndex(copyBackForwardList.getCurrentIndex() - 1)) != null && (url = itemAtIndex.getUrl()) != null && url.equalsIgnoreCase(AndroidWebViewClient.BLANK_PAGE)) {
                getOnBackPressedDispatcher().onBackPressed();
                return;
            }
            this.f58150q.Z.goBack();
        }
        this.f58150q.R.removeAllViews();
        this.f58150q.R.removeAllViewsInLayout();
        ImaAdsLoader imaAdsLoader3 = this.f58156w;
        if (imaAdsLoader3 != null) {
            imaAdsLoader3.g();
        }
        v7.a aVar3 = this.R;
        if (aVar3 != null) {
            aVar3.f79975a = null;
            aVar3.f79976b = null;
            aVar3.f79977c = null;
            aVar3.f79978d = null;
            aVar3.e = null;
            this.R = null;
        }
    }

    @Override // com.movieblast.ui.player.activities.EasyPlexPlayerActivity, com.movieblast.ui.player.activities.ChromeCastActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"ClickableViewAccessibility"})
    public final void onCreate(Bundle bundle) {
        com.kaopiz.kprogresshud.b.a(this);
        super.onCreate(bundle);
        ((q7.a) K()).W.set(Boolean.valueOf(this.n.b().P() == 1));
        this.f58101j0 = BottomSheetBehavior.m(this.f58150q.f74992b);
        ((q7.a) K()).f73645q0.set(Boolean.valueOf(!this.G));
        ((q7.a) K()).f73647r0.set(Boolean.valueOf(this.f58144i));
        if (this.f58145j.getString(this.f58148o, this.f58149p).equals(this.f58149p)) {
            finishAffinity();
        }
        this.f58143g = (PlayerViewModel) new ViewModelProvider(this, this.f).get(PlayerViewModel.class);
        this.f58106o0 = getIntent().getStringExtra("from_download");
        if (this.n.b().D() != null && !this.n.b().D().isEmpty()) {
            MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(this.n.b().D(), this);
            this.D = maxInterstitialAd;
            maxInterstitialAd.loadAd();
        }
        this.f58096e0 = new w2();
        this.f58150q.L.setLayoutManager(new LinearLayoutManager(this));
        this.f58150q.L.setHasFixedSize(true);
        this.f58150q.L.setAdapter(this.f58096e0);
        this.f58097f0 = new b1();
        this.f58098g0 = new o1();
        this.f58099h0 = new r2();
        this.f58150q.J.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        this.f58150q.J.setHasFixedSize(true);
        this.f58150q.J.setAdapter(this.f58097f0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.dismiss();
    }

    @Override // com.movieblast.ui.player.activities.EasyPlexPlayerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        v7.b bVar = this.L;
        if (bVar != null) {
            bVar.f79983g = C.TIME_UNSET;
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z2) {
    }

    @Override // com.movieblast.ui.player.activities.EasyPlexPlayerActivity, com.movieblast.ui.player.activities.ChromeCastActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (Boolean.TRUE.equals(((q7.a) K()).S.get())) {
            if (((q7.a) K()).S().equals("0")) {
                String W = ((q7.a) K()).W();
                String R = ((q7.a) K()).R();
                String S = ((q7.a) K()).S();
                this.f58155v = k5.a.c(W, R, ((q7.a) K()).V(), S, ((q7.a) K()).H(), String.valueOf(((q7.a) K()).X()), String.valueOf(((q7.a) K()).Q()), String.valueOf(((q7.a) K()).M.get()), null, null, null, null, null, null, null, null, ((q7.a) K()).b0(), ((q7.a) K()).f73632j.get(), ((q7.a) K()).t(), ((q7.a) K()).O(), ((q7.a) K()).f73639n0.get(), ((q7.a) K()).f73641o0.get(), ((q7.a) K()).P(), null, ((q7.a) K()).f73642p.get(), ((q7.a) K()).L(), ((q7.a) K()).I(), ((q7.a) K()).f73627g.get());
                e0(this.E);
                return;
            }
            if (((q7.a) K()).S().equals("1") || ((q7.a) K()).S().equals("anime")) {
                String W2 = ((q7.a) K()).W();
                String t2 = ((q7.a) K()).t();
                String S2 = ((q7.a) K()).S();
                k5.a c2 = k5.a.c(W2, t2, ((q7.a) K()).V(), S2, ((q7.a) K()).H(), String.valueOf(((q7.a) K()).X()), String.valueOf(((q7.a) K()).Q()), String.valueOf(((q7.a) K()).M.get()), Integer.valueOf(Integer.parseInt(((q7.a) K()).M())), null, ((q7.a) K()).p(), ((q7.a) K()).T(), ((q7.a) K()).N(), ((q7.a) K()).T(), Integer.valueOf(((q7.a) K()).s()), ((q7.a) K()).p(), ((q7.a) K()).b0(), ((q7.a) K()).f73632j.get(), ((q7.a) K()).t(), ((q7.a) K()).O(), ((q7.a) K()).f73639n0.get(), ((q7.a) K()).f73641o0.get(), ((q7.a) K()).P(), ((q7.a) K()).U(), ((q7.a) K()).f73642p.get(), ((q7.a) K()).L(), ((q7.a) K()).I(), ((q7.a) K()).f73627g.get());
                this.f58155v = c2;
                e0(c2);
            }
        }
    }

    @Override // e8.b
    public final void onRetry() {
        String W = ((q7.a) K()).W();
        String S = ((q7.a) K()).S();
        this.E = k5.a.c(W, null, ((q7.a) K()).V(), S, ((q7.a) K()).H(), String.valueOf(((q7.a) K()).X()), String.valueOf(((q7.a) K()).Q()), null, null, null, null, null, null, null, null, null, ((q7.a) K()).b0(), ((q7.a) K()).f73632j.get(), null, null, 0, 0, null, null, 0.0f, ((q7.a) K()).L(), ((q7.a) K()).I(), ((q7.a) K()).f73627g.get());
        d0(this.f58155v);
    }

    @Override // e8.b
    public final void p(String str) {
        this.f58150q.f75014z.setText(str);
    }

    @Override // e8.b
    @RequiresApi(api = 26)
    public final void q() {
        Duration ofSeconds;
        long millis;
        if (((q7.a) K()).S() == null || ((q7.a) K()).W() == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Object obj = this.f58151r;
            ofSeconds = Duration.ofSeconds(((q7.a) K()).f73641o0.get());
            millis = ofSeconds.toMillis();
            ((BasePlayer) obj).seekTo(millis);
        } else {
            ((BasePlayer) this.f58151r).seekTo(((q7.a) K()).f73641o0.get() * 1000);
        }
        ((q7.a) K()).f73631i0.set(Boolean.FALSE);
    }

    @Override // com.movieblast.ui.player.activities.EasyPlexPlayerActivity, com.google.android.exoplayer2.source.ads.AdsLoader.EventListener
    public final void r(AdsMediaSource.AdLoadException adLoadException, DataSpec dataSpec) {
    }

    @Override // e8.b
    public final void s() {
        int i2 = 1;
        int i10 = 0;
        ExoPlayer exoPlayer = this.f58151r;
        ImmutableList<Integer> immutableList = g8.c.h;
        UnmodifiableListIterator<Tracks.Group> listIterator = exoPlayer.f().f29220b.listIterator(0);
        while (listIterator.hasNext()) {
            if (g8.c.h.contains(Integer.valueOf(listIterator.next().f29224c.f31121d))) {
                ExoPlayer exoPlayer2 = this.f58151r;
                Tracks f2 = exoPlayer2.f();
                TrackSelectionParameters i11 = exoPlayer2.i();
                androidx.paging.h hVar = new androidx.paging.h(exoPlayer2, 6);
                g8.c cVar = new g8.c();
                z1 z1Var = new z1(i11, cVar, i2, hVar);
                cVar.f65303d = R.string.track_selection_title;
                cVar.f = z1Var;
                cVar.f65304g = this;
                while (true) {
                    ImmutableList<Integer> immutableList2 = g8.c.h;
                    if (i10 >= immutableList2.size()) {
                        cVar.show(getSupportFragmentManager(), (String) null);
                        return;
                    }
                    Integer num = immutableList2.get(i10);
                    int intValue = num.intValue();
                    ArrayList arrayList = new ArrayList();
                    UnmodifiableIterator<Tracks.Group> it = f2.a().iterator();
                    while (it.hasNext()) {
                        Tracks.Group next = it.next();
                        if (next.c() == intValue) {
                            arrayList.add(next);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        c.C1682c c1682c = new c.C1682c();
                        c1682c.l(arrayList, i11.A, i11.B.contains(num));
                        cVar.f65301b.put(intValue, c1682c);
                        cVar.f65302c.add(num);
                    }
                    i10++;
                }
            }
        }
    }

    @Override // e8.b
    public final void t(k5.a aVar) {
        if (aVar == null) {
            throw new AssertionError();
        }
    }

    @Override // e8.b
    public final void u() {
        this.f58150q.F.setVisibility(0);
        this.f58150q.n.setOnClickListener(new o7.d(this, 2));
        this.f58150q.f75003o.setOnClickListener(new com.appodeal.ads.adapters.iab.unified.m(this, 6));
        this.f58150q.O.setOnClickListener(new com.applovin.impl.mediation.debugger.ui.testmode.b(this, 8));
        this.f58150q.f74994c.setOnClickListener(new o7.g(this, 1));
    }

    @Override // e8.b
    public final void w() {
        w7.a aVar;
        g8.b bVar = this.T;
        WeakReference<EasyPlexPlayerActivity> weakReference = bVar.f65299b;
        EasyPlexPlayerActivity easyPlexPlayerActivity = weakReference != null ? weakReference.get() : null;
        WeakReference<ExoPlayer> weakReference2 = bVar.f65298a;
        ExoPlayer exoPlayer = weakReference2 != null ? weakReference2.get() : null;
        if (easyPlexPlayerActivity == null || exoPlayer == null || easyPlexPlayerActivity.isFinishing()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<w7.a> it = w7.a.e().iterator();
        while (it.hasNext()) {
            w7.a next = it.next();
            arrayList.add(easyPlexPlayerActivity.getString(next.f80414b));
            arrayList2.add(Float.valueOf(next.f80415c));
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        float f2 = exoPlayer.getPlaybackParameters().f29148b;
        Iterator<w7.a> it2 = w7.a.e().iterator();
        while (true) {
            if (!it2.hasNext()) {
                aVar = null;
                break;
            } else {
                aVar = it2.next();
                if (Math.abs(aVar.f80415c - f2) < 0.01f) {
                    break;
                }
            }
        }
        int indexOf = w7.a.e().indexOf(aVar);
        AlertDialog.Builder builder = new AlertDialog.Builder(easyPlexPlayerActivity);
        builder.setSingleChoiceItems(strArr, indexOf, new w0(bVar, arrayList2, 1, arrayList));
        AlertDialog create = builder.create();
        bVar.f65300c = create;
        if (create != null && create.getWindow() != null) {
            create.requestWindowFeature(1);
            WindowManager.LayoutParams attributes = create.getWindow().getAttributes();
            if (attributes != null) {
                attributes.gravity = 81;
                create.getWindow().setAttributes(attributes);
            }
        }
        AlertDialog alertDialog = bVar.f65300c;
        if (alertDialog == null || alertDialog.getWindow() == null) {
            return;
        }
        WeakReference<EasyPlexPlayerActivity> weakReference3 = bVar.f65299b;
        EasyPlexPlayerActivity easyPlexPlayerActivity2 = weakReference3 != null ? weakReference3.get() : null;
        if (easyPlexPlayerActivity2 == null || easyPlexPlayerActivity2.isFinishing()) {
            return;
        }
        alertDialog.getWindow().setFlags(8, 8);
        alertDialog.show();
        alertDialog.getWindow().getDecorView().setSystemUiVisibility(easyPlexPlayerActivity2.getWindow().getDecorView().getSystemUiVisibility());
        alertDialog.getWindow().clearFlags(8);
    }

    @Override // e8.b
    public final void x() {
        String S = ((q7.a) K()).S();
        if ("0".equals(S) && !((q7.a) K()).a0()) {
            W();
        } else if ("1".equals(S) && !((q7.a) K()).a0()) {
            Y();
        } else if ("anime".equals(S) && !((q7.a) K()).a0()) {
            U();
        }
        if (((q7.a) K()).a0()) {
            return;
        }
        ((q7.a) K()).f73651t0.a(1);
        if (this.n.b().P() == 1) {
            String string = this.f58145j.getString("subs_default_lang", "English");
            if (this.n.b().b0().equals("Opensubs")) {
                if ("0".equals(((q7.a) K()).S())) {
                    m mVar = this.W;
                    mVar.f74037l.n(((q7.a) K()).t()).f(jn.a.f68260b).d(qm.b.a()).b(new o7.i0(this));
                    return;
                } else {
                    m mVar2 = this.W;
                    mVar2.f74037l.n1(((q7.a) K()).M(), ((q7.a) K()).t(), ((q7.a) K()).T()).f(jn.a.f68260b).d(qm.b.a()).b(new o7.j0(this, string));
                    return;
                }
            }
            String S2 = ((q7.a) K()).S();
            if ("0".equals(S2)) {
                m mVar3 = this.W;
                mVar3.f74036j.M0(((q7.a) K()).W(), this.n.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new r0(this, string));
                return;
            }
            if ("1".equals(S2)) {
                m mVar4 = this.W;
                mVar4.f74036j.u0(((q7.a) K()).p(), this.n.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new v0(this, string));
                return;
            }
            if ("anime".equals(S2)) {
                m mVar5 = this.W;
                mVar5.f74036j.h(((q7.a) K()).p(), this.n.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new x0(this, string));
            }
        }
    }

    @Override // e8.b
    public final void y(k5.a aVar, long j10) {
        if (aVar == null) {
            throw new AssertionError();
        }
        b8.b bVar = this.N;
        c8.a aVar2 = bVar.f5953a;
        x7.c cVar = aVar2.f7250i;
        if (!(cVar instanceof z7.a) && !(cVar instanceof z7.i)) {
            if (bVar.a(bVar.e, j10) && bVar.f5954b) {
                bVar.f5954b = false;
                int i2 = bVar.f;
                if (i2 >= 0) {
                    long j11 = bVar.f5956d[i2];
                    aVar2.c(x7.b.f80639o);
                }
            } else if (!bVar.a(bVar.e, j10)) {
                bVar.f5954b = true;
            }
            if (bVar.a(bVar.f5956d, j10) && bVar.f5955c) {
                bVar.f5955c = false;
                aVar2.c(x7.b.h);
            } else if (!bVar.a(bVar.f5956d, j10)) {
                bVar.f5955c = true;
            }
        }
        if (!((q7.a) K()).W().isEmpty() && !((q7.a) K()).S().isEmpty() && ((q7.a) K()).f73641o0.get() * 1000 < j10) {
            ((q7.a) K()).f73631i0.set(Boolean.FALSE);
        }
        if (6500 < j10) {
            this.f58150q.A.animate().translationZ(this.f58150q.A.getHeight()).alpha(0.0f).setDuration(500L);
        }
        ((q7.a) K()).f73633j0.set(Boolean.valueOf(!this.f58145j.getString(this.f58148o, this.f58149p).equals(this.f58149p)));
        if (this.f58145j.getString(this.f58148o, this.f58149p).equals(this.f58149p)) {
            finishAffinity();
        }
    }

    public class k implements AdapterView.OnItemSelectedListener {
        public k() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j10) {
            Genre genre = (Genre) adapterView.getItemAtPosition(i2);
            int id2 = genre.getId();
            String name = genre.getName();
            EasyPlexMainPlayer easyPlexMainPlayer = EasyPlexMainPlayer.this;
            easyPlexMainPlayer.f58150q.f75002m.setText(name);
            m mVar = easyPlexMainPlayer.W;
            String str = easyPlexMainPlayer.n.b().f70498a;
            mVar.f74036j.j(Integer.valueOf(id2), str).f(jn.a.f68260b).d(qm.b.a()).b(new a(id2));
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }

        public class a implements rm.h<i5.a> {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f58140b;

            public a(int i2) {
                this.f58140b = i2;
            }

            @Override // rm.h
            public final void onComplete() {
            }

            @Override // rm.h
            public final void onError(@NotNull Throwable th2) {
            }

            @Override // rm.h
            @SuppressLint({"SetTextI18n"})
            public final void onNext(@NotNull i5.a aVar) {
                k kVar = k.this;
                EasyPlexMainPlayer easyPlexMainPlayer = EasyPlexMainPlayer.this;
                EasyPlexMainPlayer easyPlexMainPlayer2 = EasyPlexMainPlayer.this;
                easyPlexMainPlayer.f58095d0 = new j2(easyPlexMainPlayer2, easyPlexMainPlayer2.f58100i0, easyPlexMainPlayer2.k, easyPlexMainPlayer2.n, easyPlexMainPlayer2.U);
                MutableLiveData<String> mutableLiveData = easyPlexMainPlayer2.f58103l0;
                mutableLiveData.setValue(String.valueOf(this.f58140b));
                Transformations.switchMap(mutableLiveData, new com.mobilefuse.sdk.b(easyPlexMainPlayer2, 1)).observe(easyPlexMainPlayer2, new t(this, 5));
            }

            @Override // rm.h
            public final void a(@NotNull sm.b bVar) {
            }
        }
    }

    public class a implements rm.h<Resume> {
        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        @SuppressLint({"ClickableViewAccessibility"})
        public final void onError(@NotNull Throwable th2) {
        }

        @Override // rm.h
        public final /* bridge */ /* synthetic */ void onNext(@NotNull Resume resume) {
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }

    public class b implements rm.h<Resume> {
        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        @SuppressLint({"ClickableViewAccessibility"})
        public final void onError(@NotNull Throwable th2) {
        }

        @Override // rm.h
        public final /* bridge */ /* synthetic */ void onNext(@NotNull Resume resume) {
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }

    public class c implements rm.h<Resume> {
        public c() {
        }

        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        @SuppressLint({"ClickableViewAccessibility"})
        public final void onError(@NotNull Throwable th2) {
            ((BasePlayer) EasyPlexMainPlayer.this.f58151r).seekTo(0L);
        }

        @Override // rm.h
        public final void onNext(@NotNull Resume resume) {
            Resume resume2 = resume;
            EasyPlexMainPlayer easyPlexMainPlayer = EasyPlexMainPlayer.this;
            if (!u.p(easyPlexMainPlayer.getBaseContext()).equals(resume2.q())) {
                ((BasePlayer) easyPlexMainPlayer.f58151r).seekTo(0L);
                return;
            }
            ((BasePlayer) easyPlexMainPlayer.f58151r).seekTo(resume2.s().intValue());
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }

    public class f implements rm.h<Resume> {
        public f() {
        }

        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        @SuppressLint({"ClickableViewAccessibility"})
        public final void onError(@NotNull Throwable th2) {
            ((BasePlayer) EasyPlexMainPlayer.this.f58151r).seekTo(0L);
        }

        @Override // rm.h
        public final void onNext(@NotNull Resume resume) {
            Resume resume2 = resume;
            EasyPlexMainPlayer easyPlexMainPlayer = EasyPlexMainPlayer.this;
            if (!u.p(easyPlexMainPlayer.getBaseContext()).equals(resume2.q())) {
                ((BasePlayer) easyPlexMainPlayer.f58151r).seekTo(0L);
                return;
            }
            ((BasePlayer) easyPlexMainPlayer.f58151r).seekTo(resume2.s().intValue());
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }

    public class g implements rm.h<c5.b> {
        public g() {
        }

        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        public final void onError(@NotNull Throwable th2) {
            EasyPlexMainPlayer.this.onBackPressed();
        }

        @Override // rm.h
        public final void onNext(@NotNull c5.b bVar) {
            c5.b bVar2 = bVar;
            EasyPlexMainPlayer easyPlexMainPlayer = EasyPlexMainPlayer.this;
            if (easyPlexMainPlayer.K() == null || easyPlexMainPlayer.isFinishing()) {
                return;
            }
            List<h5.a> e = bVar2.e();
            if (e == null || e.isEmpty()) {
                easyPlexMainPlayer.onBackPressed();
                return;
            }
            int s10 = ((q7.a) easyPlexMainPlayer.K()).s();
            if (s10 < 0 || s10 >= e.size()) {
                Log.c("PLAYER", "Invalid episode index: " + s10);
                easyPlexMainPlayer.onBackPressed();
                return;
            }
            h5.a aVar = e.get(s10);
            if (s10 == e.size() - 1 || !((q7.a) easyPlexMainPlayer.K()).N().equals(aVar.k())) {
                easyPlexMainPlayer.onBackPressed();
                return;
            }
            int i2 = s10 + 1;
            if (i2 < e.size()) {
                if (bVar2.e().get(i2).q() == null || bVar2.e().get(i2).q().isEmpty()) {
                    if (easyPlexMainPlayer.isFinishing()) {
                        return;
                    }
                    t8.d.e(easyPlexMainPlayer);
                    return;
                }
                if (((q7.a) easyPlexMainPlayer.K()).b0().intValue() == 1 && l0.f(easyPlexMainPlayer.k) == 1) {
                    easyPlexMainPlayer.U.b();
                    easyPlexMainPlayer.S(bVar2, i2);
                    return;
                }
                if (easyPlexMainPlayer.n.b().i2() == 1 && ((q7.a) easyPlexMainPlayer.K()).b0().intValue() != 1 && l0.f(easyPlexMainPlayer.k) == 0) {
                    if (easyPlexMainPlayer.n.b().f1() == null || !android.support.v4.media.session.i.s(easyPlexMainPlayer.n, "clickcounter")) {
                        easyPlexMainPlayer.Z(bVar2, i2);
                        return;
                    }
                    x5.b.b(easyPlexMainPlayer);
                    if (x5.b.f80615a == easyPlexMainPlayer.n.b().K()) {
                        easyPlexMainPlayer.Z(bVar2, i2);
                        return;
                    } else {
                        x5.b.a(easyPlexMainPlayer);
                        easyPlexMainPlayer.S(bVar2, i2);
                        return;
                    }
                }
                if (easyPlexMainPlayer.n.b().i2() == 0 && ((q7.a) easyPlexMainPlayer.K()).b0().intValue() == 0) {
                    easyPlexMainPlayer.S(bVar2, i2);
                    return;
                }
                if (l0.f(easyPlexMainPlayer.k) == 1 && ((q7.a) easyPlexMainPlayer.K()).b0().intValue() == 0) {
                    easyPlexMainPlayer.S(bVar2, i2);
                } else {
                    if (easyPlexMainPlayer.isFinishing()) {
                        return;
                    }
                    t8.d.h(easyPlexMainPlayer);
                }
            }
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }

    public class h implements rm.h<c5.b> {
        public h() {
        }

        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        public final void onError(@NotNull Throwable th2) {
            EasyPlexMainPlayer.this.onBackPressed();
        }

        @Override // rm.h
        public final void onNext(@NotNull c5.b bVar) {
            c5.b bVar2 = bVar;
            EasyPlexMainPlayer easyPlexMainPlayer = EasyPlexMainPlayer.this;
            if (((q7.a) easyPlexMainPlayer.K()).s() == bVar2.e().size() - 1 || !((q7.a) easyPlexMainPlayer.K()).N().equals(bVar2.e().get(((q7.a) easyPlexMainPlayer.K()).s()).k())) {
                easyPlexMainPlayer.onBackPressed();
                return;
            }
            int s10 = ((q7.a) easyPlexMainPlayer.K()).s() + 1;
            if (bVar2.e().get(s10).q() == null || bVar2.e().get(s10).q().isEmpty()) {
                if (easyPlexMainPlayer.isFinishing()) {
                    return;
                }
                t8.d.e(easyPlexMainPlayer);
                return;
            }
            if (((q7.a) easyPlexMainPlayer.K()).b0().intValue() == 1 && l0.f(easyPlexMainPlayer.k) == 1) {
                easyPlexMainPlayer.U.b();
                easyPlexMainPlayer.R(bVar2, s10);
                return;
            }
            if (easyPlexMainPlayer.n.b().i2() == 1 && ((q7.a) easyPlexMainPlayer.K()).b0().intValue() != 1 && l0.f(easyPlexMainPlayer.k) == 0) {
                if (easyPlexMainPlayer.n.b().f1() == null || !android.support.v4.media.session.i.s(easyPlexMainPlayer.n, "clickcounter")) {
                    easyPlexMainPlayer.Z(bVar2, s10);
                    return;
                }
                x5.b.b(easyPlexMainPlayer);
                if (x5.b.f80615a == easyPlexMainPlayer.n.b().K()) {
                    easyPlexMainPlayer.Z(bVar2, s10);
                    return;
                } else {
                    x5.b.a(easyPlexMainPlayer);
                    easyPlexMainPlayer.R(bVar2, s10);
                    return;
                }
            }
            if (easyPlexMainPlayer.n.b().i2() == 0 && ((q7.a) easyPlexMainPlayer.K()).b0().intValue() == 0) {
                easyPlexMainPlayer.R(bVar2, s10);
                return;
            }
            if (l0.f(easyPlexMainPlayer.k) == 1 && ((q7.a) easyPlexMainPlayer.K()).b0().intValue() == 0) {
                easyPlexMainPlayer.R(bVar2, s10);
            } else {
                if (easyPlexMainPlayer.isFinishing()) {
                    return;
                }
                t8.d.h(easyPlexMainPlayer);
            }
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }

    public class i implements rm.h<Resume> {
        public i() {
        }

        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        @SuppressLint({"ClickableViewAccessibility"})
        public final void onError(@NotNull Throwable th2) {
            ((BasePlayer) EasyPlexMainPlayer.this.f58151r).seekTo(0L);
        }

        @Override // rm.h
        public final void onNext(@NotNull Resume resume) {
            Resume resume2 = resume;
            EasyPlexMainPlayer easyPlexMainPlayer = EasyPlexMainPlayer.this;
            if (!u.p(easyPlexMainPlayer.getBaseContext()).equals(resume2.q())) {
                ((BasePlayer) easyPlexMainPlayer.f58151r).seekTo(0L);
                return;
            }
            ((BasePlayer) easyPlexMainPlayer.f58151r).seekTo(resume2.s().intValue());
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }

    public class l implements rm.h<Resume> {
        public l() {
        }

        @Override // rm.h
        public final void onComplete() {
        }

        @Override // rm.h
        @SuppressLint({"ClickableViewAccessibility"})
        public final void onError(@NotNull Throwable th2) {
            ((BasePlayer) EasyPlexMainPlayer.this.f58151r).seekTo(0L);
        }

        @Override // rm.h
        public final void onNext(@NotNull Resume resume) {
            Resume resume2 = resume;
            EasyPlexMainPlayer easyPlexMainPlayer = EasyPlexMainPlayer.this;
            if (!u.p(easyPlexMainPlayer.getBaseContext()).equals(resume2.q())) {
                ((BasePlayer) easyPlexMainPlayer.f58151r).seekTo(0L);
                return;
            }
            ((BasePlayer) easyPlexMainPlayer.f58151r).seekTo(resume2.s().intValue());
        }

        @Override // rm.h
        public final void a(@NotNull sm.b bVar) {
        }
    }
}
