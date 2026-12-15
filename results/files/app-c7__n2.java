package c7;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Insets;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.CountDownTimer;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.PopupMenu;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.ProxyConfig;
import c7.n2;
import com.amazon.device.ads.DtbConstants;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.common.images.WebImage;
import com.movieblast.R;
import com.movieblast.data.local.entity.Animes;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.local.entity.Series;
import com.movieblast.data.model.featureds.Featured;
import com.movieblast.data.model.genres.Genre;
import com.movieblast.ui.base.BaseActivity;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.GridItemImageView;
import com.movieblast.util.NativeUtils;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.vungle.warren.Vungle;
import f0.j;
import i1.b;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import s5.m6;

/* loaded from: classes4.dex */
public final class n2 extends RecyclerView.Adapter<a> {
    public r5.a A;
    public RewardedAd D;
    public String E;
    public Series F;
    public Animes G;

    /* renamed from: i, reason: collision with root package name */
    public b7.a f6898i;

    /* renamed from: j, reason: collision with root package name */
    public MaxRewardedAd f6899j;
    public com.wortise.res.rewarded.RewardedAd k;

    /* renamed from: l, reason: collision with root package name */
    public i1.b f6900l;

    /* renamed from: m, reason: collision with root package name */
    public String f6901m;
    public CountDownTimer n;

    /* renamed from: p, reason: collision with root package name */
    public k5.a f6903p;

    /* renamed from: r, reason: collision with root package name */
    public List<Featured> f6905r;

    /* renamed from: s, reason: collision with root package name */
    public SharedPreferences f6906s;

    /* renamed from: t, reason: collision with root package name */
    public h7.c f6907t;

    /* renamed from: u, reason: collision with root package name */
    public h7.e f6908u;

    /* renamed from: v, reason: collision with root package name */
    public h7.d f6909v;

    /* renamed from: w, reason: collision with root package name */
    public Context f6910w;

    /* renamed from: x, reason: collision with root package name */
    public h7.g f6911x;

    /* renamed from: y, reason: collision with root package name */
    public r5.m f6912y;

    /* renamed from: z, reason: collision with root package name */
    public r5.k f6913z;

    /* renamed from: o, reason: collision with root package name */
    public boolean f6902o = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f6904q = false;
    public final sm.a B = new sm.a();
    public boolean C = false;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<Featured> list = this.f6905r;
        if (list != null) {
            return Math.min(list.size(), this.f6908u.b().G0());
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull a aVar, int i2) {
        int i10;
        int i11;
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        int systemBars;
        Insets insetsIgnoringVisibility;
        Rect bounds;
        int i12;
        int i13;
        final int i14;
        int i15 = 0;
        int i16 = 1;
        final a aVar2 = aVar;
        n2 n2Var = n2.this;
        final Featured featured = n2Var.f6905r.get(i2);
        if (!n2Var.C) {
            String a02 = n2Var.f6908u.b().a0();
            if (n2Var.f6908u.b().a0() != null && n2Var.f6910w.getString(R.string.applovin).equals(n2Var.f6908u.b().a0())) {
                MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(n2Var.f6908u.b().F(), (BaseActivity) n2Var.f6910w);
                n2Var.f6899j = maxRewardedAd;
                maxRewardedAd.loadAd();
            }
            if (n2Var.f6910w.getString(R.string.wortise).equals(a02)) {
                com.wortise.res.rewarded.RewardedAd rewardedAd = new com.wortise.res.rewarded.RewardedAd(n2Var.f6910w, n2Var.f6908u.b().q2());
                n2Var.k = rewardedAd;
                rewardedAd.loadAd();
            }
            if (n2Var.f6910w.getString(R.string.vungle).equals(a02)) {
                Vungle.loadAd(n2Var.f6908u.b().f2(), new n3());
            }
            if (n2Var.f6908u.b().a0() != null && "Admob".equals(n2Var.f6908u.b().a0())) {
                aVar2.f();
            }
            n2Var.f6910w.getString(R.string.appodeal).equals(n2Var.f6908u.b().a0());
            n2Var.C = true;
        }
        BaseActivity baseActivity = (BaseActivity) n2Var.f6910w;
        MutableLiveData<String> mutableLiveData = t8.u.f78984a;
        baseActivity.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        int i17 = (int) (r7.heightPixels * 0.75d);
        m6 m6Var = aVar2.f6915b;
        m6Var.f75201j.getLayoutParams().height = i17;
        GridItemImageView gridItemImageView = m6Var.f75201j;
        gridItemImageView.requestLayout();
        int w12 = n2Var.f6908u.b().w1();
        TextView textView = m6Var.f75196b;
        if (w12 == 1) {
            textView.setText(n2Var.f6910w.getString(R.string.play_trailer));
        }
        r1 r1Var = new r1(aVar2, i15);
        LinearLayout linearLayout = m6Var.f75197c;
        linearLayout.setOnClickListener(r1Var);
        a7.a aVar3 = new a7.a(aVar2, i16);
        LinearLayout linearLayout2 = m6Var.k;
        linearLayout2.setOnClickListener(aVar3);
        c2 c2Var = new c2(aVar2, i15);
        TextView textView2 = m6Var.f;
        textView2.setOnClickListener(c2Var);
        n2Var.f6900l = new i1.b(n2Var.f6910w);
        if (n2Var.f6908u.b().N0() != null && !m4.b.b(n2Var.f6908u)) {
            i1.b.e = a6.n0.h(n2Var.f6908u, n2Var.f6900l);
        }
        i1.b bVar = n2Var.f6900l;
        String str = t8.c.k;
        bVar.getClass();
        i1.b.f66269d = str;
        boolean equals = "Anime".equals(featured.C());
        ImageView imageView = m6Var.f75198d;
        TextView textView3 = m6Var.n;
        FrameLayout frameLayout = m6Var.f75206q;
        TextView textView4 = m6Var.f75204o;
        RelativeLayout relativeLayout = m6Var.h;
        TextView textView5 = m6Var.f75202l;
        if (equals) {
            textView5.setText(featured.u());
            m6Var.f75209t.setText(String.valueOf(featured.D()));
            try {
                aVar2.i(featured.A());
            } catch (ParseException e) {
                e.printStackTrace();
            }
            relativeLayout.setVisibility(8);
            textView4.setText(featured.B());
            int i18 = 1;
            if (featured.y() == 1) {
                i14 = 0;
                textView3.setVisibility(0);
            } else {
                i14 = 0;
                textView3.setVisibility(8);
            }
            frameLayout.setOnClickListener(new b7.u0(i18, aVar2, featured));
            imageView.setOnClickListener(new h1(i14, aVar2, featured));
            textView.setOnClickListener(new View.OnClickListener() { // from class: c7.i1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i14) {
                        case 0:
                            n2.a aVar4 = aVar2;
                            n2.this.A.a(String.valueOf(featured.s())).f(jn.a.f68260b).d(qm.b.a()).b(new h2(aVar4));
                            break;
                        default:
                            n2.a aVar5 = aVar2;
                            n2 n2Var2 = n2.this;
                            r5.m mVar = n2Var2.f6912y;
                            a6.m0.f(mVar.f74036j.M0(String.valueOf(featured.s()), n2Var2.f6908u.b().f70498a).f(jn.a.f68260b)).b(new q2(aVar5));
                            break;
                    }
                }
            });
            if (n2Var.f6912y.f74032c.d(Integer.parseInt(String.valueOf(featured.s())))) {
                imageView.setImageResource(R.drawable.ic_in_favorite);
                textView2.setText(n2Var.f6910w.getText(R.string.added_mylist));
            } else {
                imageView.setImageResource(R.drawable.add_from_queue);
                textView2.setText(n2Var.f6910w.getText(R.string.add_to_my_list_player));
            }
        } else if ("Serie".equals(featured.C())) {
            m6Var.f75209t.setText(String.valueOf(featured.D()));
            relativeLayout.setVisibility(8);
            if (n2Var.f6908u.b().F0() != 1 || n2Var.f6911x.b().a() == null) {
                if (n2Var.f6912y.f74031b.b(Integer.parseInt(String.valueOf(featured.s())))) {
                    imageView.setImageResource(R.drawable.ic_in_favorite);
                    textView2.setText(n2Var.f6910w.getText(R.string.added_mylist));
                } else {
                    imageView.setImageResource(R.drawable.add_from_queue);
                    textView2.setText(n2Var.f6910w.getText(R.string.add_to_my_list_player));
                }
            } else {
                a6.m0.f(n2Var.f6913z.f74021a.i(String.valueOf(featured.s())).f(jn.a.f68260b)).b(new p2(aVar2));
            }
            try {
                aVar2.i(featured.A());
            } catch (ParseException e2) {
                e2.printStackTrace();
            }
            aVar2.j(featured, "serie");
            int i19 = 2;
            textView.setOnClickListener(new a6.c(i19, aVar2, featured));
            textView4.setText(featured.B());
            textView5.setText(featured.u());
            frameLayout.setOnClickListener(new a6.d(i19, aVar2, featured));
            if (featured.y() == 1) {
                textView3.setVisibility(0);
            } else {
                textView3.setVisibility(8);
            }
        } else if ("Movie".equals(featured.C())) {
            m6Var.f75209t.setText(String.valueOf(featured.D()));
            relativeLayout.setVisibility(8);
            if (n2Var.f6908u.b().F0() != 1 || n2Var.f6911x.b().a() == null) {
                if (n2Var.f6912y.f74030a.b(Integer.parseInt(String.valueOf(featured.s())))) {
                    textView2.setText(n2Var.f6910w.getText(R.string.added_mylist));
                    imageView.setImageResource(R.drawable.ic_in_favorite);
                } else {
                    textView2.setText(n2Var.f6910w.getText(R.string.add_to_my_list_player));
                    imageView.setImageResource(R.drawable.add_from_queue);
                }
            } else {
                n2Var.f6913z.f74021a.o1(String.valueOf(featured.s())).f(jn.a.f68260b).d(qm.b.a()).b(new u2(aVar2));
            }
            try {
                aVar2.i(featured.A());
            } catch (ParseException e10) {
                e10.printStackTrace();
            }
            aVar2.j(featured, "movie");
            final int i20 = 1;
            if (featured.y() == 1) {
                textView3.setVisibility(0);
            } else {
                textView3.setVisibility(8);
            }
            textView4.setText(featured.B());
            textView5.setText(featured.u());
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: c7.i1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i20) {
                        case 0:
                            n2.a aVar4 = aVar2;
                            n2.this.A.a(String.valueOf(featured.s())).f(jn.a.f68260b).d(qm.b.a()).b(new h2(aVar4));
                            break;
                        default:
                            n2.a aVar5 = aVar2;
                            n2 n2Var2 = n2.this;
                            r5.m mVar = n2Var2.f6912y;
                            a6.m0.f(mVar.f74036j.M0(String.valueOf(featured.s()), n2Var2.f6908u.b().f70498a).f(jn.a.f68260b)).b(new q2(aVar5));
                            break;
                    }
                }
            });
            textView.setOnClickListener(new j1(aVar2, featured, i20));
        } else if ("Streaming".equals(featured.C())) {
            relativeLayout.setVisibility(8);
            if (n2Var.f6908u.b().w1() == 1) {
                linearLayout.setVisibility(8);
            }
            frameLayout.setOnClickListener(new g1(0, aVar2, featured));
            if (featured.y() == 1) {
                m6Var.f75199g.setVisibility(0);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).setMargins(100, 0, 100, 0);
                textView.requestLayout();
            }
            m6Var.f75200i.setVisibility(8);
            linearLayout2.setVisibility(8);
            m6Var.f75208s.setVisibility(0);
            textView.setText(R.string.watch_live_streaming);
            textView4.setText(featured.B());
            textView5.setText(featured.u());
            textView.setOnClickListener(new c7.a(2, aVar2, featured));
        } else if (TypedValues.Custom.NAME.equals(featured.C())) {
            relativeLayout.setVisibility(0);
            linearLayout2.setVisibility(8);
            textView.setVisibility(8);
            textView5.setVisibility(8);
            textView4.setText(featured.B());
            frameLayout.setOnClickListener(new k1(aVar2, featured, 1));
        }
        t8.g e02 = ((t8.g) ((t8.h) com.bumptech.glide.c.f(n2Var.f6910w)).q().U(featured.x())).W().e0(R.color.app_background);
        j.a aVar4 = f0.j.f64757a;
        e02.X(aVar4).h0(m0.g.c()).N(gridItemImageView);
        t8.g h02 = ((t8.g) ((t8.h) com.bumptech.glide.c.f(n2Var.f6910w)).q().U(featured.w())).a0().X(aVar4).h0(m0.g.c());
        BaseActivity baseActivity2 = (BaseActivity) n2Var.f6910w;
        if (Build.VERSION.SDK_INT >= 30) {
            currentWindowMetrics = baseActivity2.getWindowManager().getCurrentWindowMetrics();
            windowInsets = currentWindowMetrics.getWindowInsets();
            systemBars = WindowInsets.Type.systemBars();
            insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(systemBars);
            bounds = currentWindowMetrics.getBounds();
            int width = bounds.width();
            i12 = insetsIgnoringVisibility.left;
            i13 = insetsIgnoringVisibility.right;
            i10 = (width - i12) - i13;
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            baseActivity2.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            i10 = displayMetrics.widthPixels;
        }
        BaseActivity baseActivity3 = (BaseActivity) n2Var.f6910w;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        baseActivity3.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics2);
        t8.g d02 = h02.d0(i10, displayMetrics2.heightPixels);
        GridItemImageView gridItemImageView2 = m6Var.f75203m;
        d02.N(gridItemImageView2);
        if (featured.r() == 1) {
            gridItemImageView2.setVisibility(0);
            i11 = 8;
        } else {
            i11 = 8;
            gridItemImageView2.setVisibility(8);
        }
        String z2 = featured.z();
        TextView textView6 = m6Var.f75205p;
        if (z2 != null) {
            textView6.setText(featured.z());
        } else {
            textView6.setVisibility(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        int i10 = m6.f75195u;
        return new a((m6) ViewDataBinding.inflateInternal(from, R.layout.row_item_featured, viewGroup, false, DataBindingUtil.getDefaultComponent()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.C = false;
        this.D = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(@NonNull a aVar) {
        super.onViewDetachedFromWindow(aVar);
        this.C = false;
        this.D = null;
    }

    public class a extends RecyclerView.ViewHolder {

        /* renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int f6914d = 0;

        /* renamed from: b, reason: collision with root package name */
        public final m6 f6915b;

        /* renamed from: c7.n2$a$a, reason: collision with other inner class name */
        public class C0056a implements b.a {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ CastSession f6917a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Media f6918b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f6919c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ String f6920d;
            public final /* synthetic */ String e;
            public final /* synthetic */ Integer f;

            /* renamed from: g, reason: collision with root package name */
            public final /* synthetic */ String f6921g;
            public final /* synthetic */ String h;

            /* renamed from: i, reason: collision with root package name */
            public final /* synthetic */ String f6922i;

            /* renamed from: j, reason: collision with root package name */
            public final /* synthetic */ String f6923j;
            public final /* synthetic */ String k;

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ String f6924l;

            /* renamed from: m, reason: collision with root package name */
            public final /* synthetic */ String f6925m;
            public final /* synthetic */ Integer n;

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ Integer f6926o;

            /* renamed from: p, reason: collision with root package name */
            public final /* synthetic */ float f6927p;

            public C0056a(CastSession castSession, Media media, int i2, String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num2, Integer num3, float f) {
                this.f6917a = castSession;
                this.f6918b = media;
                this.f6919c = i2;
                this.f6920d = str;
                this.e = str2;
                this.f = num;
                this.f6921g = str3;
                this.h = str4;
                this.f6922i = str5;
                this.f6923j = str6;
                this.k = str7;
                this.f6924l = str8;
                this.f6925m = str9;
                this.n = num2;
                this.f6926o = num3;
                this.f6927p = f;
            }

            @Override // i1.b.a
            public final void a(final ArrayList<k1.a> arrayList, boolean z2) {
                a aVar = a.this;
                if (!z2) {
                    CastSession castSession = this.f6917a;
                    Media media = this.f6918b;
                    if (castSession != null && castSession.c()) {
                        aVar.h(media.h0().get(0).a().get(0), castSession, arrayList.get(0).f68415c, media);
                        return;
                    }
                    int Y1 = n2.this.f6908u.b().Y1();
                    n2 n2Var = n2.this;
                    if (Y1 != 1) {
                        String id2 = media.getId();
                        List<h5.b> q2 = media.h0().get(0).a().get(0).q();
                        int i2 = this.f6919c;
                        String D = q2.get(i2).D();
                        String str = arrayList.get(0).f68415c;
                        Integer valueOf = Integer.valueOf(media.V());
                        int z3 = media.h0().get(0).a().get(0).q().get(i2).z();
                        int intValue = this.n.intValue();
                        int intValue2 = this.f6926o.intValue();
                        String str2 = n2Var.E;
                        String name = media.getName();
                        String s10 = media.h0().get(0).a().get(0).q().get(i2).s();
                        String r3 = media.h0().get(0).a().get(0).q().get(i2).r();
                        int q10 = media.h0().get(0).a().get(0).q().get(i2).q();
                        n2Var.f6903p = k5.a.c(id2, null, D, "anime", this.f6920d, str, this.e, null, this.f, this.f6921g, this.h, this.f6922i, this.f6923j, this.k, null, this.f6924l, valueOf, z3, null, this.f6925m, intValue, intValue2, str2, name, this.f6927p, s10, r3, q10);
                        Intent intent = new Intent(n2Var.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                        intent.putExtra("easyplex_media_key", n2Var.f6903p);
                        intent.putExtra("movie", media);
                        n2Var.f6910w.startActivity(intent);
                        return;
                    }
                    final Dialog dialog = new Dialog(n2Var.f6910w);
                    WindowManager.LayoutParams g2 = a6.j0.g(a6.b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
                    a6.k0.o(dialog, g2);
                    g2.gravity = 80;
                    g2.width = -1;
                    g2.height = -1;
                    LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
                    LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
                    LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
                    LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
                    int i10 = 1;
                    linearLayout.setOnClickListener(new a6.z2(this, arrayList, media, dialog, i10));
                    linearLayout2.setOnClickListener(new b7.s0(this, arrayList, media, dialog, i10));
                    linearLayout4.setOnClickListener(new j2(this, arrayList, media, dialog, 0));
                    final Integer num = this.f6926o;
                    final float f = this.f6927p;
                    final Media media2 = this.f6918b;
                    final int i11 = this.f6919c;
                    final String str3 = this.f6920d;
                    final String str4 = this.e;
                    final Integer num2 = this.f;
                    final String str5 = this.f6921g;
                    final String str6 = this.h;
                    final String str7 = this.f6922i;
                    final String str8 = this.f6923j;
                    final String str9 = this.k;
                    final String str10 = this.f6924l;
                    final String str11 = this.f6925m;
                    final Integer num3 = this.n;
                    linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: c7.k2
                        public final /* synthetic */ String f = "anime";

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            n2.a aVar2 = n2.a.this;
                            n2 n2Var2 = n2.this;
                            Media media3 = media2;
                            String id3 = media3.getId();
                            List<h5.b> q11 = media3.h0().get(0).a().get(0).q();
                            int i12 = i11;
                            String D2 = q11.get(i12).D();
                            String str12 = ((k1.a) arrayList.get(0)).f68415c;
                            Integer valueOf2 = Integer.valueOf(media3.V());
                            int z10 = media3.h0().get(0).a().get(0).q().get(i12).z();
                            String K = media3.K();
                            int intValue3 = num3.intValue();
                            int intValue4 = num.intValue();
                            n2 n2Var3 = n2.this;
                            String str13 = n2Var3.E;
                            String name2 = media3.getName();
                            String s11 = media3.h0().get(0).a().get(0).q().get(i12).s();
                            String r6 = media3.h0().get(0).a().get(0).q().get(i12).r();
                            int q12 = media3.h0().get(0).a().get(0).q().get(i12).q();
                            n2Var2.f6903p = k5.a.c(id3, null, D2, this.f, str3, str12, str4, null, num2, str5, str6, str7, str8, str9, null, str10, valueOf2, z10, K, str11, intValue3, intValue4, str13, name2, f, s11, r6, q12);
                            Intent intent2 = new Intent(n2Var3.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                            intent2.putExtra("easyplex_media_key", n2Var3.f6903p);
                            intent2.putExtra("movie", media3);
                            n2Var3.f6910w.startActivity(intent2);
                            dialog.hide();
                        }
                    });
                    dialog.show();
                    dialog.getWindow().setAttributes(g2);
                    dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.b0(dialog, 5));
                    dialog.show();
                    dialog.getWindow().setAttributes(g2);
                } else if (arrayList != null) {
                    CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        charSequenceArr[i12] = arrayList.get(i12).f68414b;
                    }
                    AlertDialog.Builder builder = new AlertDialog.Builder(n2.this.f6910w, R.style.MyAlertDialogTheme);
                    builder.setTitle(n2.this.f6910w.getString(R.string.select_qualities));
                    builder.setCancelable(true);
                    final Integer num4 = this.f6926o;
                    final float f2 = this.f6927p;
                    final CastSession castSession2 = this.f6917a;
                    final Media media3 = this.f6918b;
                    final int i13 = this.f6919c;
                    final String str12 = this.f6920d;
                    final String str13 = this.e;
                    final Integer num5 = this.f;
                    final String str14 = this.f6921g;
                    final String str15 = this.h;
                    final String str16 = this.f6922i;
                    final String str17 = this.f6923j;
                    final String str18 = this.k;
                    final String str19 = this.f6924l;
                    final String str20 = this.f6925m;
                    final Integer num6 = this.n;
                    builder.setItems(charSequenceArr, new DialogInterface.OnClickListener() { // from class: c7.i2
                        public final /* synthetic */ String h = "anime";

                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, final int i14) {
                            final n2.a.C0056a c0056a = n2.a.C0056a.this;
                            n2.a aVar2 = n2.a.this;
                            CastSession castSession3 = castSession2;
                            final Media media4 = media3;
                            final ArrayList arrayList2 = arrayList;
                            if (castSession3 != null && castSession3.c()) {
                                aVar2.h(media4.h0().get(0).a().get(0), castSession3, ((k1.a) arrayList2.get(i14)).f68415c, media4);
                                return;
                            }
                            int Y12 = n2.this.f6908u.b().Y1();
                            final int i15 = i13;
                            final String str21 = str12;
                            final String str22 = str13;
                            final Integer num7 = num5;
                            final String str23 = str14;
                            final String str24 = str15;
                            final String str25 = str16;
                            final String str26 = str17;
                            final String str27 = str18;
                            final String str28 = str19;
                            final String str29 = str20;
                            final Integer num8 = num6;
                            final Integer num9 = num4;
                            final float f10 = f2;
                            n2 n2Var2 = n2.this;
                            if (Y12 != 1) {
                                n2Var2.f6903p = k5.a.c(media4.getId(), null, media4.h0().get(0).a().get(0).q().get(i15).D(), this.h, str21, ((k1.a) arrayList2.get(i14)).f68415c, str22, null, num7, str23, str24, str25, str26, str27, null, str28, Integer.valueOf(media4.V()), media4.h0().get(0).a().get(0).q().get(i15).z(), null, str29, num8.intValue(), num9.intValue(), n2Var2.E, media4.getName(), f10, media4.h0().get(0).a().get(0).q().get(i15).s(), media4.h0().get(0).a().get(0).q().get(i15).r(), media4.h0().get(0).a().get(0).q().get(i15).q());
                                Intent intent2 = new Intent(n2Var2.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                                intent2.putExtra("easyplex_media_key", n2Var2.f6903p);
                                intent2.putExtra("movie", media4);
                                n2Var2.f6910w.startActivity(intent2);
                                return;
                            }
                            final Dialog dialog2 = new Dialog(n2Var2.f6910w);
                            WindowManager.LayoutParams g9 = a6.j0.g(a6.b3.d(dialog2, 1, R.layout.dialog_bottom_stream, false), 0);
                            a6.k0.o(dialog2, g9);
                            g9.gravity = 80;
                            g9.width = -1;
                            g9.height = -1;
                            LinearLayout linearLayout5 = (LinearLayout) dialog2.findViewById(R.id.vlc);
                            LinearLayout linearLayout6 = (LinearLayout) dialog2.findViewById(R.id.mxPlayer);
                            LinearLayout linearLayout7 = (LinearLayout) dialog2.findViewById(R.id.easyplexPlayer);
                            LinearLayout linearLayout8 = (LinearLayout) dialog2.findViewById(R.id.webCast);
                            linearLayout5.setOnClickListener(new f2(c0056a, arrayList2, i14, media4, dialog2));
                            linearLayout6.setOnClickListener(new a6.q2(i14, 2, dialog2, c0056a, arrayList2, media4));
                            linearLayout8.setOnClickListener(new l2(c0056a, arrayList2, i14, media4, dialog2, 0));
                            linearLayout7.setOnClickListener(new View.OnClickListener() { // from class: c7.m2
                                public final /* synthetic */ String f = "anime";

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    n2.a aVar3 = n2.a.this;
                                    n2 n2Var3 = n2.this;
                                    Media media5 = media4;
                                    String id3 = media5.getId();
                                    List<h5.b> q11 = media5.h0().get(0).a().get(0).q();
                                    int i16 = i15;
                                    String D2 = q11.get(i16).D();
                                    String str30 = ((k1.a) arrayList2.get(i14)).f68415c;
                                    Integer valueOf2 = Integer.valueOf(media5.V());
                                    int z10 = media5.h0().get(0).a().get(0).q().get(i16).z();
                                    String K = media5.K();
                                    int intValue3 = num8.intValue();
                                    int intValue4 = num9.intValue();
                                    n2 n2Var4 = n2.this;
                                    String str31 = n2Var4.E;
                                    String name2 = media5.getName();
                                    String s11 = media5.h0().get(0).a().get(0).q().get(i16).s();
                                    String r6 = media5.h0().get(0).a().get(0).q().get(i16).r();
                                    int q12 = media5.h0().get(0).a().get(0).q().get(i16).q();
                                    n2Var3.f6903p = k5.a.c(id3, null, D2, this.f, str21, str30, str22, null, num7, str23, str24, str25, str26, str27, null, str28, valueOf2, z10, K, str29, intValue3, intValue4, str31, name2, f10, s11, r6, q12);
                                    Intent intent3 = new Intent(n2Var4.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                                    intent3.putExtra("easyplex_media_key", n2Var4.f6903p);
                                    intent3.putExtra("movie", media5);
                                    n2Var4.f6910w.startActivity(intent3);
                                    dialog2.hide();
                                }
                            });
                            dialog2.show();
                            dialog2.getWindow().setAttributes(g9);
                            dialog2.findViewById(R.id.bt_close).setOnClickListener(new a6.c1(dialog2, 7));
                            dialog2.show();
                            dialog2.getWindow().setAttributes(g9);
                        }
                    });
                    builder.show();
                } else {
                    Toast.makeText(n2.this.f6910w, "NULL", 0).show();
                }
            }

            @Override // i1.b.a
            public final void onError() {
                Toast.makeText(n2.this.f6910w, "Error", 0).show();
            }
        }

        public class b implements b.a {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Media f6929a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f6930b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f6931c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ String f6932d;
            public final /* synthetic */ Integer e;
            public final /* synthetic */ String f;

            /* renamed from: g, reason: collision with root package name */
            public final /* synthetic */ String f6933g;
            public final /* synthetic */ String h;

            /* renamed from: i, reason: collision with root package name */
            public final /* synthetic */ String f6934i;

            /* renamed from: j, reason: collision with root package name */
            public final /* synthetic */ String f6935j;
            public final /* synthetic */ String k;

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ int f6936l;

            /* renamed from: m, reason: collision with root package name */
            public final /* synthetic */ String f6937m;
            public final /* synthetic */ Integer n;

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ Integer f6938o;

            /* renamed from: p, reason: collision with root package name */
            public final /* synthetic */ float f6939p;

            public b(Media media, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, int i2, String str10, Integer num2, Integer num3, float f) {
                this.f6929a = media;
                this.f6930b = str;
                this.f6931c = str2;
                this.f6932d = str3;
                this.e = num;
                this.f = str4;
                this.f6933g = str5;
                this.h = str6;
                this.f6934i = str7;
                this.f6935j = str8;
                this.k = str9;
                this.f6936l = i2;
                this.f6937m = str10;
                this.n = num2;
                this.f6938o = num3;
                this.f6939p = f;
            }

            @Override // i1.b.a
            public final void a(final ArrayList<k1.a> arrayList, boolean z2) {
                a aVar = a.this;
                if (!z2) {
                    n2 n2Var = n2.this;
                    Media media = this.f6929a;
                    String id2 = media.getId();
                    String str = arrayList.get(0).f68415c;
                    Integer valueOf = Integer.valueOf(media.V());
                    int intValue = this.n.intValue();
                    int intValue2 = this.f6938o.intValue();
                    n2 n2Var2 = n2.this;
                    String str2 = n2Var2.E;
                    String name = media.getName();
                    String s10 = media.h0().get(0).a().get(0).q().get(0).s();
                    String r3 = media.h0().get(0).a().get(0).q().get(0).r();
                    int q2 = media.h0().get(0).a().get(0).q().get(0).q();
                    n2Var.f6903p = k5.a.c(id2, null, this.f6930b, "anime", this.f6931c, str, this.f6932d, null, this.e, this.f, this.f6933g, this.h, this.f6934i, this.f6935j, null, this.k, valueOf, this.f6936l, null, this.f6937m, intValue, intValue2, str2, name, this.f6939p, s10, r3, q2);
                    Intent intent = new Intent(n2Var2.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                    intent.putExtra("easyplex_media_key", n2Var2.f6903p);
                    intent.putExtra("movie", media);
                    n2Var2.f6910w.startActivity(intent);
                    return;
                }
                if (arrayList != null) {
                    CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        charSequenceArr[i2] = arrayList.get(i2).f68414b;
                    }
                    AlertDialog.Builder builder = new AlertDialog.Builder(n2.this.f6910w, R.style.MyAlertDialogTheme);
                    builder.setTitle(n2.this.f6910w.getString(R.string.select_qualities));
                    builder.setCancelable(true);
                    final Integer num = this.f6938o;
                    final float f = this.f6939p;
                    final Media media2 = this.f6929a;
                    final String str3 = this.f6930b;
                    final String str4 = this.f6931c;
                    final String str5 = this.f6932d;
                    final Integer num2 = this.e;
                    final String str6 = this.f;
                    final String str7 = this.f6933g;
                    final String str8 = this.h;
                    final String str9 = this.f6934i;
                    final String str10 = this.f6935j;
                    final String str11 = this.k;
                    final int i10 = this.f6936l;
                    final String str12 = this.f6937m;
                    final Integer num3 = this.n;
                    builder.setItems(charSequenceArr, new DialogInterface.OnClickListener() { // from class: c7.o2
                        public final /* synthetic */ String f = "anime";

                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            n2.a aVar2 = n2.a.this;
                            n2 n2Var3 = n2.this;
                            Media media3 = media2;
                            String id3 = media3.getId();
                            String str13 = ((k1.a) arrayList.get(i11)).f68415c;
                            Integer valueOf2 = Integer.valueOf(media3.V());
                            int intValue3 = num3.intValue();
                            int intValue4 = num.intValue();
                            n2 n2Var4 = n2.this;
                            String str14 = n2Var4.E;
                            String name2 = media3.getName();
                            String s11 = media3.h0().get(0).a().get(0).q().get(0).s();
                            String r6 = media3.h0().get(0).a().get(0).q().get(0).r();
                            int q10 = media3.h0().get(0).a().get(0).q().get(0).q();
                            n2Var3.f6903p = k5.a.c(id3, null, str3, this.f, str4, str13, str5, null, num2, str6, str7, str8, str9, str10, null, str11, valueOf2, i10, null, str12, intValue3, intValue4, str14, name2, f, s11, r6, q10);
                            Intent intent2 = new Intent(n2Var4.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                            intent2.putExtra("easyplex_media_key", n2Var4.f6903p);
                            intent2.putExtra("movie", media3);
                            n2Var4.f6910w.startActivity(intent2);
                        }
                    });
                    builder.show();
                } else {
                    Toast.makeText(n2.this.f6910w, "NULL", 0).show();
                }
            }

            @Override // i1.b.a
            public final void onError() {
                Toast.makeText(n2.this.f6910w, "Error", 0).show();
            }
        }

        public class f extends RewardedAdLoadCallback {
            public f() {
            }

            @Override // com.google.android.gms.ads.AdLoadCallback
            public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                n2 n2Var = n2.this;
                n2Var.D = null;
                n2Var.getClass();
            }

            @Override // com.google.android.gms.ads.AdLoadCallback
            public final void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                a aVar = a.this;
                n2.this.getClass();
                n2.this.D = rewardedAd;
            }
        }

        public class h implements b.a {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ CastSession f6950a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Media f6951b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f6952c;

            public h(CastSession castSession, Media media, int i2) {
                this.f6950a = castSession;
                this.f6951b = media;
                this.f6952c = i2;
            }

            @Override // i1.b.a
            public final void a(ArrayList<k1.a> arrayList, boolean z2) {
                a aVar = a.this;
                if (z2) {
                    if (arrayList == null) {
                        Toast.makeText(n2.this.f6910w, "NULL", 0).show();
                        return;
                    }
                    CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        charSequenceArr[i2] = arrayList.get(i2).f68414b;
                    }
                    AlertDialog.Builder builder = new AlertDialog.Builder(n2.this.f6910w, R.style.MyAlertDialogTheme);
                    builder.setTitle(n2.this.f6910w.getString(R.string.select_qualities));
                    builder.setCancelable(true);
                    builder.setItems(charSequenceArr, new a6.d2(this, this.f6950a, this.f6951b, arrayList, this.f6952c));
                    builder.show();
                    return;
                }
                int i10 = this.f6952c;
                CastSession castSession = this.f6950a;
                Media media = this.f6951b;
                if (castSession != null && castSession.c()) {
                    aVar.h(media.h0().get(0).a().get(0), castSession, arrayList.get(i10).f68415c, media);
                    return;
                }
                if (n2.this.f6908u.b().Y1() != 1) {
                    a.b(aVar, arrayList.get(0).f68415c, media.h0().get(0).a().get(0), media, media.h0().get(0).a().get(0).q().get(i10));
                    return;
                }
                Dialog dialog = new Dialog(n2.this.f6910w);
                WindowManager.LayoutParams g2 = a6.j0.g(a6.b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
                a6.k0.o(dialog, g2);
                g2.gravity = 80;
                g2.width = -1;
                g2.height = -1;
                LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
                LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
                LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
                LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
                int i11 = 3;
                linearLayout.setOnClickListener(new a6.r3(this, arrayList, media, dialog, i11));
                linearLayout2.setOnClickListener(new a6.s3(this, arrayList, media, dialog, i11));
                linearLayout4.setOnClickListener(new c7.g(this, arrayList, media, dialog, 1));
                linearLayout3.setOnClickListener(new a6.z0(this, arrayList, this.f6951b, this.f6952c, dialog));
                dialog.show();
                dialog.getWindow().setAttributes(g2);
                dialog.findViewById(R.id.bt_close).setOnClickListener(new b7.j(dialog, 4));
                dialog.show();
                dialog.getWindow().setAttributes(g2);
            }

            @Override // i1.b.a
            public final void onError() {
                Toast.makeText(n2.this.f6910w, "Error", 0).show();
            }
        }

        public class i implements b.a {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ CastSession f6954a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Media f6955b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f6956c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ String f6957d;
            public final /* synthetic */ String e;
            public final /* synthetic */ Integer f;

            /* renamed from: g, reason: collision with root package name */
            public final /* synthetic */ String f6958g;
            public final /* synthetic */ String h;

            /* renamed from: i, reason: collision with root package name */
            public final /* synthetic */ String f6959i;

            /* renamed from: j, reason: collision with root package name */
            public final /* synthetic */ String f6960j;
            public final /* synthetic */ String k;

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ String f6961l;

            /* renamed from: m, reason: collision with root package name */
            public final /* synthetic */ int f6962m;
            public final /* synthetic */ String n;

            /* renamed from: o, reason: collision with root package name */
            public final /* synthetic */ Integer f6963o;

            /* renamed from: p, reason: collision with root package name */
            public final /* synthetic */ Integer f6964p;

            /* renamed from: q, reason: collision with root package name */
            public final /* synthetic */ float f6965q;

            /* renamed from: r, reason: collision with root package name */
            public final /* synthetic */ String f6966r;

            /* renamed from: s, reason: collision with root package name */
            public final /* synthetic */ String f6967s;

            /* renamed from: t, reason: collision with root package name */
            public final /* synthetic */ int f6968t;

            public i(CastSession castSession, Media media, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, int i2, String str10, Integer num2, Integer num3, float f, String str11, String str12, int i10) {
                this.f6954a = castSession;
                this.f6955b = media;
                this.f6956c = str;
                this.f6957d = str2;
                this.e = str3;
                this.f = num;
                this.f6958g = str4;
                this.h = str5;
                this.f6959i = str6;
                this.f6960j = str7;
                this.k = str8;
                this.f6961l = str9;
                this.f6962m = i2;
                this.n = str10;
                this.f6963o = num2;
                this.f6964p = num3;
                this.f6965q = f;
                this.f6966r = str11;
                this.f6967s = str12;
                this.f6968t = i10;
            }

            @Override // i1.b.a
            public final void a(final ArrayList<k1.a> arrayList, boolean z2) {
                a aVar = a.this;
                if (!z2) {
                    CastSession castSession = this.f6954a;
                    Media media = this.f6955b;
                    if (castSession != null && castSession.c()) {
                        aVar.h(media.h0().get(0).a().get(0), castSession, arrayList.get(0).f68415c, media);
                        return;
                    }
                    int Y1 = n2.this.f6908u.b().Y1();
                    n2 n2Var = n2.this;
                    if (Y1 != 1) {
                        n2Var.f6903p = k5.a.c(media.getId(), null, this.f6956c, "1", this.f6957d, arrayList.get(0).f68415c, this.e, null, this.f, this.f6958g, this.h, this.f6959i, this.f6960j, this.k, null, this.f6961l, Integer.valueOf(media.V()), this.f6962m, media.K(), this.n, this.f6963o.intValue(), this.f6964p.intValue(), n2Var.E, media.getName(), this.f6965q, this.f6966r, this.f6967s, this.f6968t);
                        Intent intent = new Intent(n2Var.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                        intent.putExtra("easyplex_media_key", n2Var.f6903p);
                        intent.putExtra("movie", media);
                        n2Var.f6910w.startActivity(intent);
                        return;
                    }
                    final Dialog dialog = new Dialog(n2Var.f6910w);
                    dialog.requestWindowFeature(1);
                    dialog.setContentView(R.layout.dialog_bottom_stream);
                    dialog.setCancelable(false);
                    Window window = dialog.getWindow();
                    Objects.requireNonNull(window);
                    WindowManager.LayoutParams g2 = a6.j0.g(window, 0);
                    a6.k0.o(dialog, g2);
                    g2.gravity = 80;
                    g2.width = -1;
                    g2.height = -1;
                    LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
                    LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
                    LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
                    LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
                    linearLayout.setOnClickListener(new a6.b2(this, arrayList, media, dialog, 5));
                    linearLayout2.setOnClickListener(new a6.p2(this, arrayList, media, dialog, 3));
                    linearLayout4.setOnClickListener(new z1(this, arrayList, media, dialog, 1));
                    final String str = this.f6967s;
                    final int i2 = this.f6968t;
                    final Media media2 = this.f6955b;
                    final String str2 = this.f6956c;
                    final String str3 = this.f6957d;
                    final String str4 = this.e;
                    final Integer num = this.f;
                    final String str5 = this.f6958g;
                    final String str6 = this.h;
                    final String str7 = this.f6959i;
                    final String str8 = this.f6960j;
                    final String str9 = this.k;
                    final String str10 = this.f6961l;
                    final int i10 = this.f6962m;
                    final String str11 = this.n;
                    final Integer num2 = this.f6963o;
                    final Integer num3 = this.f6964p;
                    final float f = this.f6965q;
                    final String str12 = this.f6966r;
                    linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: c7.s3
                        public final /* synthetic */ String f = "1";

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            n2.a aVar2 = n2.a.this;
                            n2 n2Var2 = n2.this;
                            Media media3 = media2;
                            String id2 = media3.getId();
                            String str13 = ((k1.a) arrayList.get(0)).f68415c;
                            Integer valueOf = Integer.valueOf(media3.V());
                            String K = media3.K();
                            int intValue = num2.intValue();
                            int intValue2 = num3.intValue();
                            n2 n2Var3 = n2.this;
                            n2Var2.f6903p = k5.a.c(id2, null, str2, this.f, str3, str13, str4, null, num, str5, str6, str7, str8, str9, null, str10, valueOf, i10, K, str11, intValue, intValue2, n2Var3.E, media3.getName(), f, str12, str, i2);
                            Intent intent2 = new Intent(n2Var3.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                            intent2.putExtra("easyplex_media_key", n2Var3.f6903p);
                            intent2.putExtra("movie", media3);
                            n2Var3.f6910w.startActivity(intent2);
                            dialog.hide();
                        }
                    });
                    dialog.show();
                    dialog.getWindow().setAttributes(g2);
                    dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.v0(dialog, 5));
                    dialog.show();
                    dialog.getWindow().setAttributes(g2);
                } else if (arrayList != null) {
                    CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        charSequenceArr[i11] = arrayList.get(i11).f68414b;
                    }
                    AlertDialog.Builder builder = new AlertDialog.Builder(n2.this.f6910w, R.style.MyAlertDialogTheme);
                    builder.setTitle(n2.this.f6910w.getString(R.string.select_qualities));
                    builder.setCancelable(true);
                    final String str13 = this.f6967s;
                    final int i12 = this.f6968t;
                    final CastSession castSession2 = this.f6954a;
                    final Media media3 = this.f6955b;
                    final String str14 = this.f6956c;
                    final String str15 = this.f6957d;
                    final String str16 = this.e;
                    final Integer num4 = this.f;
                    final String str17 = this.f6958g;
                    final String str18 = this.h;
                    final String str19 = this.f6959i;
                    final String str20 = this.f6960j;
                    final String str21 = this.k;
                    final String str22 = this.f6961l;
                    final int i13 = this.f6962m;
                    final String str23 = this.n;
                    final Integer num5 = this.f6963o;
                    final Integer num6 = this.f6964p;
                    final float f2 = this.f6965q;
                    final String str24 = this.f6966r;
                    builder.setItems(charSequenceArr, new DialogInterface.OnClickListener() { // from class: c7.r3
                        public final /* synthetic */ String h = "1";

                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, final int i14) {
                            final n2.a.i iVar = n2.a.i.this;
                            n2.a aVar2 = n2.a.this;
                            CastSession castSession3 = castSession2;
                            final Media media4 = media3;
                            final ArrayList arrayList2 = arrayList;
                            if (castSession3 != null && castSession3.c()) {
                                aVar2.h(media4.h0().get(0).a().get(0), castSession3, ((k1.a) arrayList2.get(i14)).f68415c, media4);
                                return;
                            }
                            int Y12 = n2.this.f6908u.b().Y1();
                            final String str25 = str14;
                            final String str26 = str15;
                            final String str27 = str16;
                            final Integer num7 = num4;
                            final String str28 = str17;
                            final String str29 = str18;
                            final String str30 = str19;
                            final String str31 = str20;
                            final String str32 = str21;
                            final String str33 = str22;
                            final int i15 = i13;
                            final String str34 = str23;
                            final Integer num8 = num5;
                            final Integer num9 = num6;
                            final float f10 = f2;
                            final String str35 = str24;
                            final String str36 = str13;
                            final int i16 = i12;
                            n2 n2Var2 = n2.this;
                            if (Y12 != 1) {
                                n2Var2.f6903p = k5.a.c(media4.getId(), null, str25, this.h, str26, ((k1.a) arrayList2.get(i14)).f68415c, str27, null, num7, str28, str29, str30, str31, str32, null, str33, Integer.valueOf(media4.V()), i15, media4.K(), str34, num8.intValue(), num9.intValue(), n2Var2.E, media4.getName(), f10, str35, str36, i16);
                                Intent intent2 = new Intent(n2Var2.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                                intent2.putExtra("easyplex_media_key", n2Var2.f6903p);
                                intent2.putExtra("movie", media4);
                                n2Var2.f6910w.startActivity(intent2);
                                return;
                            }
                            final Dialog dialog2 = new Dialog(n2Var2.f6910w);
                            WindowManager.LayoutParams g9 = a6.j0.g(a6.b3.d(dialog2, 1, R.layout.dialog_bottom_stream, false), 0);
                            a6.k0.o(dialog2, g9);
                            g9.gravity = 80;
                            g9.width = -1;
                            g9.height = -1;
                            LinearLayout linearLayout5 = (LinearLayout) dialog2.findViewById(R.id.vlc);
                            LinearLayout linearLayout6 = (LinearLayout) dialog2.findViewById(R.id.mxPlayer);
                            LinearLayout linearLayout7 = (LinearLayout) dialog2.findViewById(R.id.easyplexPlayer);
                            LinearLayout linearLayout8 = (LinearLayout) dialog2.findViewById(R.id.webCast);
                            linearLayout5.setOnClickListener(new t3(iVar, arrayList2, i14, media4, dialog2, 0));
                            linearLayout6.setOnClickListener(new u3(iVar, arrayList2, i14, media4, dialog2, 0));
                            linearLayout8.setOnClickListener(new a6.t3(iVar, arrayList2, i14, media4, dialog2, 3));
                            linearLayout7.setOnClickListener(new View.OnClickListener() { // from class: c7.v3
                                public final /* synthetic */ String f = "1";

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    n2.a aVar3 = n2.a.this;
                                    n2 n2Var3 = n2.this;
                                    Media media5 = media4;
                                    String id2 = media5.getId();
                                    String str37 = ((k1.a) arrayList2.get(i14)).f68415c;
                                    Integer valueOf = Integer.valueOf(media5.V());
                                    String K = media5.K();
                                    int intValue = num8.intValue();
                                    int intValue2 = num9.intValue();
                                    n2 n2Var4 = n2.this;
                                    n2Var3.f6903p = k5.a.c(id2, null, str25, this.f, str26, str37, str27, null, num7, str28, str29, str30, str31, str32, null, str33, valueOf, i15, K, str34, intValue, intValue2, n2Var4.E, media5.getName(), f10, str35, str36, i16);
                                    Intent intent3 = new Intent(n2Var4.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                                    intent3.putExtra("easyplex_media_key", n2Var4.f6903p);
                                    intent3.putExtra("movie", media5);
                                    n2Var4.f6910w.startActivity(intent3);
                                    dialog2.hide();
                                }
                            });
                            dialog2.show();
                            dialog2.getWindow().setAttributes(g9);
                            dialog2.findViewById(R.id.bt_close).setOnClickListener(new a6.l(dialog2, 2));
                            dialog2.show();
                            dialog2.getWindow().setAttributes(g9);
                        }
                    });
                    builder.show();
                } else {
                    Toast.makeText(n2.this.f6910w, "NULL", 0).show();
                }
            }

            @Override // i1.b.a
            public final void onError() {
                Toast.makeText(n2.this.f6910w, "Error", 0).show();
            }
        }

        public a(@NonNull m6 m6Var) {
            super(m6Var.getRoot());
            this.f6915b = m6Var;
        }

        public static void b(a aVar, String str, h5.a aVar2, Media media, h5.b bVar) {
            aVar.getClass();
            String valueOf = String.valueOf(media.h0().get(0).b());
            Integer j10 = a6.i0.j(media.h0().get(0).a().get(0));
            String k = media.h0().get(0).a().get(0).k();
            String valueOf2 = String.valueOf(media.h0().get(0).a().get(0).i());
            String d10 = media.h0().get(0).d();
            String d11 = media.h0().get(0).d();
            String valueOf3 = String.valueOf(media.h0().get(0).a().get(0).i());
            String o3 = media.h0().get(0).a().get(0).o();
            float parseFloat = Float.parseFloat(media.h0().get(0).a().get(0).r());
            StringBuilder q2 = a6.w0.q("S0", d10, ExifInterface.LONGITUDE_EAST);
            q2.append(media.h0().get(0).a().get(0).e());
            q2.append(" : ");
            q2.append(media.h0().get(0).a().get(0).k());
            String sb2 = q2.toString();
            String U = media.U();
            Integer g2 = media.h0().get(0).a().get(0).g();
            Integer n = media.h0().get(0).a().get(0).n();
            String d12 = media.h0().get(0).d();
            String d13 = media.h0().get(0).d();
            int z2 = bVar.z();
            int q10 = bVar.q();
            String s10 = bVar.s();
            String r3 = bVar.r();
            String id2 = media.getId();
            Integer valueOf4 = Integer.valueOf(media.V());
            String K = media.K();
            int intValue = g2.intValue();
            int intValue2 = n.intValue();
            n2 n2Var = n2.this;
            n2Var.f6903p = k5.a.c(id2, null, null, "1", sb2, str, o3, null, j10, d10, valueOf3, valueOf, k, d11, null, valueOf2, valueOf4, z2, K, U, intValue, intValue2, n2Var.E, media.getName(), parseFloat, s10, r3, q10);
            Intent intent = new Intent(n2Var.f6910w, (Class<?>) EasyPlexMainPlayer.class);
            intent.putExtra("easyplex_media_key", n2Var.f6903p);
            intent.putExtra("movie", media);
            n2Var.f6910w.startActivity(intent);
            t8.i.a(aVar2, media, n2Var.f6907t, n2Var.f6912y, n2Var.E, d12, valueOf, d13, "1", n2Var.f6909v, n2Var.f6908u);
        }

        public static void c(a aVar, Media media, String str, String str2, int i2) {
            aVar.getClass();
            Iterator<Genre> it = media.G().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                n2 n2Var = n2.this;
                if (!hasNext) {
                    Intent intent = new Intent(n2Var.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                    intent.putExtra("easyplex_media_key", k5.a.c(media.getId(), null, str2, "0", media.p0(), str, media.q(), null, null, null, null, null, null, null, null, null, Integer.valueOf(media.V()), media.y0().get(i2).g(), media.K(), media.U(), media.H().intValue(), media.i0().intValue(), n2Var.E, null, media.C0(), media.y0().get(i2).c(), media.y0().get(i2).b(), media.y0().get(i2).a()));
                    intent.putExtra("movie", media);
                    n2Var.f6910w.startActivity(intent);
                    t8.i.b(media, n2Var.f6907t, n2Var.f6912y, n2Var.E, n2Var.f6909v, n2Var.f6908u);
                    return;
                }
                n2Var.E = it.next().getName();
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:127:0x02d4, code lost:
        
            if (r18.equals("streaming") == false) goto L111;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void d(c7.n2.a r16, com.movieblast.data.local.entity.Media r17, java.lang.String r18) {
            /*
                Method dump skipped, instructions count: 928
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: c7.n2.a.d(c7.n2$a, com.movieblast.data.local.entity.Media, java.lang.String):void");
        }

        public static void e(a aVar) {
            n2 n2Var = n2.this;
            Context context = n2Var.f6910w;
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return;
            }
            t8.d.c(n2Var.f6910w, "If you are using any Ad-blockers like Adguard DNS or DNS ad-blockers etc, Please Disable Ad-blocker and Restart app then Try again.");
        }

        public final void f() {
            n2 n2Var = n2.this;
            if (n2Var.D == null) {
                n2Var.getClass();
                RewardedAd.load(n2Var.f6910w, n2Var.f6908u.b().r(), new AdRequest.Builder().build(), new f());
            }
        }

        public final void g(Media media, CastSession castSession, String str) {
            MediaMetadata mediaMetadata = new MediaMetadata(1);
            mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", media.p0());
            mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", media.p0());
            mediaMetadata.j1(new WebImage(0, 0, Uri.parse(media.U())));
            ArrayList arrayList = new ArrayList();
            MediaInfo.Builder builder = new MediaInfo.Builder(str);
            builder.b(1);
            builder.f33661c = mediaMetadata;
            builder.e = arrayList;
            MediaInfo a10 = builder.a();
            RemoteMediaClient j10 = castSession.j();
            if (j10 == null) {
                vt.a.a("FeaturedAdapter").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
                return;
            }
            n2 n2Var = n2.this;
            s7.a b10 = s7.a.b(n2Var.f6910w);
            PopupMenu popupMenu = new PopupMenu(n2Var.f6910w, this.f6915b.f75196b);
            popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
            popupMenu.setOnMenuItemClickListener(new e2(this, a10, 0, j10));
            popupMenu.show();
        }

        public final void h(h5.a aVar, CastSession castSession, String str, Media media) {
            String k = aVar.k();
            String o3 = aVar.o();
            String str2 = media.getName() + " : S0" + media.h0().get(0).d() + ExifInterface.LONGITUDE_EAST + aVar.e() + " : " + aVar.k();
            MediaMetadata mediaMetadata = new MediaMetadata(1);
            mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", str2);
            mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", k);
            mediaMetadata.j1(new WebImage(0, 0, Uri.parse(o3)));
            ArrayList arrayList = new ArrayList();
            MediaInfo.Builder builder = new MediaInfo.Builder(str);
            builder.b(1);
            builder.f33661c = mediaMetadata;
            builder.e = arrayList;
            MediaInfo a10 = builder.a();
            RemoteMediaClient j10 = castSession.j();
            if (j10 == null) {
                vt.a.a("TAG").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
                return;
            }
            n2 n2Var = n2.this;
            s7.a b10 = s7.a.b(n2Var.f6910w);
            PopupMenu popupMenu = new PopupMenu(n2Var.f6910w, this.f6915b.f75196b);
            popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
            popupMenu.setOnMenuItemClickListener(new q1(this, a10, 0, j10));
            popupMenu.show();
        }

        public final void i(String str) throws ParseException {
            m6 m6Var = this.f6915b;
            if (str == null || str.trim().isEmpty()) {
                m6Var.f75207r.setText("");
                return;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            m6Var.f75207r.setText(new SimpleDateFormat("yyyy").format(simpleDateFormat.parse(str)));
        }

        public final void j(Featured featured, String str) {
            boolean equals = str.equals("movie");
            m6 m6Var = this.f6915b;
            if (!equals) {
                if (str.equals("serie")) {
                    m6Var.f75198d.setOnClickListener(new k1(this, featured, 0));
                    return;
                }
                return;
            }
            m6Var.f75198d.setOnClickListener(new j1(this, featured, 0));
            n2 n2Var = n2.this;
            int w12 = n2Var.f6908u.b().w1();
            TextView textView = m6Var.f75196b;
            if (w12 == 1) {
                textView.setText(R.string.play_trailer);
                return;
            }
            boolean z2 = n2Var.f6906s.getBoolean("main_account", false);
            r5.m mVar = n2Var.f6912y;
            int parseInt = Integer.parseInt(String.valueOf(featured.s()));
            h7.c cVar = n2Var.f6907t;
            int intValue = (z2 ? cVar.c().x() : cVar.b().b()).intValue();
            boolean z3 = mVar.f74046v.getBoolean("main_account", false);
            a5.l lVar = mVar.e;
            if (z3 ? lVar.a(parseInt, intValue) : lVar.c(parseInt, intValue)) {
                textView.setText(R.string.resume);
            } else {
                textView.setText(R.string.lecture);
            }
        }

        @SuppressLint({"StaticFieldLeak"})
        public final void k(final Media media) {
            n2 n2Var = n2.this;
            final CastSession i2 = a7.h.i(n2Var.f6910w);
            if (n2Var.f6908u.b().A1() == 1) {
                String[] strArr = new String[media.y0().size()];
                for (int i10 = 0; i10 < media.y0().size(); i10++) {
                    strArr[i10] = String.valueOf(media.y0().get(i10).l());
                    if (n2Var.f6908u.b().A0() == 1) {
                        strArr[i10] = media.y0().get(i10).l() + " - " + media.y0().get(i10).h();
                    } else {
                        strArr[i10] = media.y0().get(i10).l();
                    }
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(n2Var.f6910w, R.style.MyAlertDialogTheme);
                builder.setTitle(n2Var.f6910w.getString(R.string.select_qualities));
                builder.setCancelable(true);
                builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: c7.s1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        n2.a aVar = n2.a.this;
                        aVar.getClass();
                        Media media2 = media;
                        if (media2.y0().get(i11).f() != null && !media2.y0().get(i11).f().isEmpty()) {
                            t8.c.f78949o = media2.y0().get(i11).f();
                        }
                        if (media2.y0().get(i11).n() != null && !media2.y0().get(i11).n().isEmpty()) {
                            t8.c.f78950p = media2.y0().get(i11).n();
                        }
                        int d10 = media2.y0().get(i11).d();
                        n2 n2Var2 = n2.this;
                        if (d10 == 1) {
                            Intent intent = new Intent(n2Var2.f6910w, (Class<?>) EmbedActivity.class);
                            intent.putExtra("link", media2.y0().get(i11).i());
                            n2Var2.f6910w.startActivity(intent);
                            dialogInterface.dismiss();
                        } else if (media2.y0().get(i11).m() == 1) {
                            o5.a aVar2 = media2.y0().get(i11);
                            i1.b bVar = n2Var2.f6900l;
                            bVar.f66272b = new h3(aVar, media2, aVar2, i11);
                            bVar.b(media2.y0().get(i11).i());
                        } else {
                            CastSession castSession = i2;
                            if (castSession != null && castSession.c()) {
                                String i12 = media2.y0().get(i11).i();
                                if (!i12.startsWith(ProxyConfig.MATCH_HTTP)) {
                                    String concat = DtbConstants.HTTPS.concat(i12);
                                    i12 = (n2Var2.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var2.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                                }
                                aVar.g(media2, castSession, i12);
                            } else if (n2Var2.f6908u.b().Y1() == 1) {
                                Dialog dialog = new Dialog(n2Var2.f6910w);
                                WindowManager.LayoutParams g2 = a6.j0.g(a6.b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
                                a6.k0.o(dialog, g2);
                                g2.gravity = 80;
                                g2.width = -1;
                                g2.height = -1;
                                LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
                                LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
                                LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
                                LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
                                String i13 = media2.y0().get(i11).i();
                                if (!i13.startsWith(ProxyConfig.MATCH_HTTP)) {
                                    String concat2 = DtbConstants.HTTPS.concat(i13);
                                    i13 = (n2Var2.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var2.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                                }
                                String str = i13;
                                if (n2Var2.f6908u.b().f1() != null && android.support.v4.media.session.i.s(n2Var2.f6908u, "linkcheck")) {
                                    a7.i.p(str);
                                }
                                linearLayout.setOnClickListener(new m(i11, dialog, aVar, media2, str));
                                linearLayout2.setOnClickListener(new a6.f1(aVar, str, media2, i11, dialog, 2));
                                linearLayout4.setOnClickListener(new a6.b2(aVar, str, media2, dialog, 4));
                                linearLayout3.setOnClickListener(new f2(i11, 0, dialog, aVar, media2, str));
                                dialog.show();
                                dialog.getWindow().setAttributes(g2);
                                dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.d0(dialog, 5));
                                dialog.show();
                                dialog.getWindow().setAttributes(g2);
                            } else {
                                String i14 = media2.y0().get(i11).i();
                                if (!i14.startsWith(ProxyConfig.MATCH_HTTP)) {
                                    String concat3 = DtbConstants.HTTPS.concat(i14);
                                    i14 = (n2Var2.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var2.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : x5.d.a(concat3);
                                }
                                if (n2Var2.f6908u.b().f1() != null && android.support.v4.media.session.i.s(n2Var2.f6908u, "linkcheck")) {
                                    a7.i.p(i14);
                                }
                                aVar.q(media2, i14, i11);
                            }
                        }
                        dialogInterface.dismiss();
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
                Intent intent = new Intent(n2Var.f6910w, (Class<?>) EmbedActivity.class);
                intent.putExtra("link", media.y0().get(0).i());
                n2Var.f6910w.startActivity(intent);
                return;
            }
            if (media.y0().get(0).m() == 1) {
                o5.a aVar = media.y0().get(0);
                i1.b bVar = n2Var.f6900l;
                bVar.f66272b = new h3(this, media, aVar, 0);
                bVar.b(media.y0().get(0).i());
                return;
            }
            if (i2 != null && i2.c()) {
                String i11 = media.y0().get(0).i();
                if (!i11.startsWith(ProxyConfig.MATCH_HTTP)) {
                    String concat = DtbConstants.HTTPS.concat(i11);
                    i11 = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                }
                g(media, i2, i11);
                return;
            }
            if (n2Var.f6908u.b().Y1() != 1) {
                String i12 = media.y0().get(0).i();
                if (!i12.startsWith(ProxyConfig.MATCH_HTTP)) {
                    String concat2 = DtbConstants.HTTPS.concat(i12);
                    i12 = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                }
                if (n2Var.f6908u.b().f1() != null && android.support.v4.media.session.i.s(n2Var.f6908u, "linkcheck")) {
                    a7.i.p(i12);
                }
                q(media, i12, 0);
                return;
            }
            Dialog dialog = new Dialog(n2Var.f6910w);
            WindowManager.LayoutParams g2 = a6.j0.g(a6.b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
            a6.k0.o(dialog, g2);
            g2.gravity = 80;
            g2.width = -1;
            g2.height = -1;
            LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
            LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
            LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
            LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
            String i13 = media.y0().get(0).i();
            if (!i13.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat3 = DtbConstants.HTTPS.concat(i13);
                i13 = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : x5.d.a(concat3);
            }
            String str = i13;
            if (n2Var.f6908u.b().f1() != null && android.support.v4.media.session.i.s(n2Var.f6908u, "linkcheck")) {
                a7.i.p(str);
            }
            int i14 = 2;
            linearLayout.setOnClickListener(new a6.r3(this, str, media, dialog, i14));
            linearLayout2.setOnClickListener(new a6.s3(this, str, media, dialog, i14));
            linearLayout4.setOnClickListener(new t1(0, dialog, this, media, str));
            linearLayout3.setOnClickListener(new u1(this, media, str, dialog));
            dialog.show();
            dialog.getWindow().setAttributes(g2);
            dialog.findViewById(R.id.bt_close).setOnClickListener(new b7.j(dialog, 2));
            dialog.show();
            dialog.getWindow().setAttributes(g2);
        }

        public final void l(Media media) {
            n2 n2Var = n2.this;
            CastSession i2 = a7.h.i(n2Var.f6910w);
            if (n2Var.f6908u.b().A1() == 1) {
                String[] strArr = new String[media.h0().get(0).a().get(0).q().size()];
                for (int i10 = 0; i10 < media.h0().get(0).a().get(0).q().size(); i10++) {
                    if (n2Var.f6908u.b().A0() == 1) {
                        strArr[i10] = media.h0().get(0).a().get(0).q().get(i10).D() + " - " + media.h0().get(0).a().get(0).q().get(i10).A();
                    } else {
                        strArr[i10] = String.valueOf(media.h0().get(0).a().get(0).q().get(i10).D());
                    }
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(n2Var.f6910w, R.style.MyAlertDialogTheme);
                builder.setTitle(R.string.source_quality);
                builder.setCancelable(true);
                builder.setItems(strArr, new o(this, media, 1, i2));
                builder.show();
                return;
            }
            String valueOf = String.valueOf(media.h0().get(0).b());
            Integer j10 = a6.i0.j(media.h0().get(0).a().get(0));
            String k = media.h0().get(0).a().get(0).k();
            String valueOf2 = String.valueOf(media.h0().get(0).a().get(0).p());
            String d10 = media.h0().get(0).d();
            String d11 = media.h0().get(0).d();
            String valueOf3 = String.valueOf(media.h0().get(0).a().get(0).p());
            String o3 = media.h0().get(0).a().get(0).o();
            String D = media.h0().get(0).a().get(0).q().get(0).D();
            StringBuilder q2 = a6.w0.q("S0", d10, ExifInterface.LONGITUDE_EAST);
            q2.append(media.h0().get(0).a().get(0).e());
            q2.append(" : ");
            q2.append(media.h0().get(0).a().get(0).k());
            String sb2 = q2.toString();
            String C = media.h0().get(0).a().get(0).q().get(0).C();
            String q10 = media.q();
            Integer g2 = media.h0().get(0).a().get(0).g();
            Integer n = media.h0().get(0).a().get(0).n();
            int z2 = media.h0().get(0).a().get(0).q().get(0).z();
            float parseFloat = Float.parseFloat(media.h0().get(0).a().get(0).r());
            int q11 = media.h0().get(0).a().get(0).q().get(0).q();
            String s10 = media.h0().get(0).a().get(0).q().get(0).s();
            String r3 = media.h0().get(0).a().get(0).q().get(0).r();
            Iterator<Genre> it = media.G().iterator();
            while (it.hasNext()) {
                n2Var.E = it.next().getName();
            }
            if (media.h0().get(0).a().get(0).q().get(0).u() == 1) {
                Intent intent = new Intent(n2Var.f6910w, (Class<?>) EmbedActivity.class);
                intent.putExtra("link", C);
                n2Var.f6910w.startActivity(intent);
                return;
            }
            if (media.h0().get(0).a().get(0).q().get(0).F() == 1) {
                i1.b bVar = n2Var.f6900l;
                bVar.f66272b = new b(media, D, sb2, o3, j10, d10, valueOf3, valueOf, k, d11, valueOf2, z2, q10, g2, n, parseFloat);
                bVar.b(C);
                return;
            }
            String str = C;
            if (!str.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat = DtbConstants.HTTPS.concat(str);
                str = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
            }
            String str2 = str;
            if (n2Var.f6908u.b().f1() != null && android.support.v4.media.session.i.s(n2Var.f6908u, "linkcheck")) {
                a7.i.p(str2);
            }
            n2Var.f6903p = k5.a.c(media.getId(), null, D, "anime", sb2, str2, o3, null, j10, d10, valueOf3, valueOf, k, d11, null, valueOf2, Integer.valueOf(media.V()), z2, null, q10, g2.intValue(), n.intValue(), n2Var.E, media.getName(), parseFloat, s10, r3, q11);
            Intent intent2 = new Intent(n2Var.f6910w, (Class<?>) EasyPlexMainPlayer.class);
            intent2.putExtra("easyplex_media_key", n2Var.f6903p);
            intent2.putExtra("movie", media);
            n2Var.f6910w.startActivity(intent2);
        }

        public final void m(final Media media) {
            String checkSecureEnvi;
            n2 n2Var = n2.this;
            CastSession i2 = a7.h.i(n2Var.f6910w);
            if (n2Var.f6908u.b().A1() == 1) {
                String[] strArr = new String[media.h0().get(0).a().get(0).q().size()];
                for (int i10 = 0; i10 < media.h0().get(0).a().get(0).q().size(); i10++) {
                    if (n2Var.f6908u.b().A0() == 1) {
                        strArr[i10] = media.h0().get(0).a().get(0).q().get(i10).D() + " - " + media.h0().get(0).a().get(0).q().get(i10).A();
                    } else {
                        strArr[i10] = String.valueOf(media.h0().get(0).a().get(0).q().get(i10).D());
                    }
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(n2Var.f6910w, R.style.MyAlertDialogTheme);
                builder.setTitle(R.string.source_quality);
                builder.setCancelable(true);
                builder.setItems(strArr, new l1(this, media, 0, i2));
                builder.show();
                return;
            }
            if (media.h0().get(0).a().get(0).q().get(0).y() != null && !media.h0().get(0).a().get(0).q().get(0).y().isEmpty()) {
                t8.c.f78949o = media.h0().get(0).a().get(0).q().get(0).y();
            }
            if (media.h0().get(0).a().get(0).q().get(0).G() != null && !media.h0().get(0).a().get(0).q().get(0).G().isEmpty()) {
                t8.c.f78950p = media.h0().get(0).a().get(0).q().get(0).G();
            }
            final String valueOf = String.valueOf(media.h0().get(0).b());
            final Integer j10 = a6.i0.j(media.h0().get(0).a().get(0));
            final String k = media.h0().get(0).a().get(0).k();
            final String valueOf2 = String.valueOf(media.h0().get(0).a().get(0).i());
            final String d10 = media.h0().get(0).d();
            final String d11 = media.h0().get(0).d();
            final String valueOf3 = String.valueOf(media.h0().get(0).a().get(0).i());
            final String o3 = media.h0().get(0).a().get(0).o();
            final float parseFloat = Float.parseFloat(media.h0().get(0).a().get(0).r());
            final String D = media.h0().get(0).a().get(0).q().get(0).D();
            StringBuilder q2 = a6.w0.q("S0", d10, ExifInterface.LONGITUDE_EAST);
            q2.append(media.h0().get(0).a().get(0).e());
            q2.append(" : ");
            q2.append(media.h0().get(0).a().get(0).k());
            final String sb2 = q2.toString();
            String C = media.h0().get(0).a().get(0).q().get(0).C();
            final String U = media.U();
            final Integer g2 = media.h0().get(0).a().get(0).g();
            final Integer n = media.h0().get(0).a().get(0).n();
            final int z2 = media.h0().get(0).a().get(0).q().get(0).z();
            final int q10 = media.h0().get(0).a().get(0).q().get(0).q();
            final String s10 = media.h0().get(0).a().get(0).q().get(0).s();
            final String r3 = media.h0().get(0).a().get(0).q().get(0).r();
            Iterator<Genre> it = media.G().iterator();
            while (it.hasNext()) {
                n2Var.E = it.next().getName();
            }
            if (media.h0().get(0).a().get(0).q().get(0).u() == 1) {
                Intent intent = new Intent(n2Var.f6910w, (Class<?>) EmbedActivity.class);
                intent.putExtra("link", C);
                n2Var.f6910w.startActivity(intent);
                return;
            }
            if (media.h0().get(0).a().get(0).q().get(0).F() == 1) {
                i1.b bVar = n2Var.f6900l;
                bVar.f66272b = new i(i2, media, D, sb2, o3, j10, d10, valueOf3, valueOf, k, d11, valueOf2, z2, U, g2, n, parseFloat, s10, r3, q10);
                bVar.b(C);
                return;
            }
            String str = C;
            if (i2 != null && i2.c()) {
                if (str.startsWith(ProxyConfig.MATCH_HTTP)) {
                    checkSecureEnvi = str;
                } else {
                    String concat = DtbConstants.HTTPS.concat(str);
                    checkSecureEnvi = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                }
                h(media.h0().get(0).a().get(0), i2, checkSecureEnvi, media);
                return;
            }
            if (n2Var.f6908u.b().Y1() != 1) {
                if (!str.startsWith(ProxyConfig.MATCH_HTTP)) {
                    String concat2 = DtbConstants.HTTPS.concat(str);
                    str = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                }
                String str2 = str;
                if (n2Var.f6908u.b().f1() != null && android.support.v4.media.session.i.s(n2Var.f6908u, "linkcheck")) {
                    a7.i.p(str2);
                }
                n2Var.f6903p = k5.a.c(media.getId(), null, D, "1", sb2, str2, o3, null, j10, d10, valueOf3, valueOf, k, d11, null, valueOf2, Integer.valueOf(media.V()), z2, media.K(), U, g2.intValue(), n.intValue(), n2Var.E, media.getName(), parseFloat, s10, r3, q10);
                Intent intent2 = new Intent(n2Var.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                intent2.putExtra("easyplex_media_key", n2Var.f6903p);
                intent2.putExtra("movie", media);
                n2Var.f6910w.startActivity(intent2);
                return;
            }
            final Dialog dialog = new Dialog(n2Var.f6910w);
            WindowManager.LayoutParams g9 = a6.j0.g(a6.b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
            a6.k0.o(dialog, g9);
            g9.gravity = 80;
            g9.width = -1;
            g9.height = -1;
            LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
            LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
            LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
            LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
            if (!str.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat3 = DtbConstants.HTTPS.concat(str);
                str = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : x5.d.a(concat3);
            }
            final String str3 = str;
            if (n2Var.f6908u.b().f1() != null && android.support.v4.media.session.i.s(n2Var.f6908u, "linkcheck")) {
                a7.i.p(str3);
            }
            linearLayout.setOnClickListener(new a6.x((Object) this, str3, (Object) media, dialog, 1));
            linearLayout2.setOnClickListener(new m1(this, str3, media, dialog));
            linearLayout4.setOnClickListener(new n1(0, dialog, this, media, str3));
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: c7.o1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n2.a aVar = n2.a.this;
                    aVar.getClass();
                    Media media2 = media;
                    String id2 = media2.getId();
                    Integer valueOf4 = Integer.valueOf(media2.V());
                    String K = media2.K();
                    int intValue = g2.intValue();
                    int intValue2 = n.intValue();
                    n2 n2Var2 = n2.this;
                    n2Var2.f6903p = k5.a.c(id2, null, D, "1", sb2, str3, o3, null, j10, d10, valueOf3, valueOf, k, d11, null, valueOf2, valueOf4, z2, K, U, intValue, intValue2, n2Var2.E, media2.getName(), parseFloat, s10, r3, q10);
                    Intent intent3 = new Intent(n2Var2.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                    intent3.putExtra("easyplex_media_key", n2Var2.f6903p);
                    intent3.putExtra("movie", media2);
                    n2Var2.f6910w.startActivity(intent3);
                    dialog.hide();
                }
            });
            dialog.show();
            dialog.getWindow().setAttributes(g9);
            dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.l(dialog, 1));
            dialog.show();
            dialog.getWindow().setAttributes(g9);
        }

        public final void n(Media media) {
            n2 n2Var;
            Iterator<Genre> it = media.G().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                n2Var = n2.this;
                if (!hasNext) {
                    break;
                }
                Genre next = it.next();
                this.f6915b.f75202l.setText(next.getName());
                n2Var.f6901m = next.getName();
            }
            CastSession i2 = a7.h.i(n2Var.f6910w);
            if (n2Var.f6908u.b().b1() != 1) {
                if (media.z() == 1) {
                    r(media.M());
                    return;
                }
                if (i2 != null && i2.c()) {
                    p(media, media.M());
                    return;
                } else {
                    if (n2Var.f6908u.b().Y1() == 1) {
                        startStreamFromExternalLaunchers(media, media.M(), media.J(), null);
                        return;
                    }
                    t8.u.R((FragmentActivity) n2Var.f6910w, media, media.M(), null);
                    throw null;
                }
            }
            if (n2Var.f6908u.b().A1() == 1) {
                String[] strArr = new String[media.y0().size()];
                for (int i10 = 0; i10 < media.y0().size(); i10++) {
                    if (n2Var.f6908u.b().A0() == 1) {
                        strArr[i10] = media.y0().get(i10).l() + " - " + media.y0().get(i10).h();
                    } else {
                        strArr[i10] = media.y0().get(i10).l();
                    }
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(n2Var.f6910w, R.style.MyAlertDialogTheme);
                builder.setTitle(n2Var.f6910w.getString(R.string.select_qualities));
                builder.setCancelable(true);
                builder.setItems(strArr, new p1(this, media, 0, i2));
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
                r(media.y0().get(0).i());
                return;
            }
            if (i2 != null && i2.c()) {
                p(media, media.y0().get(0).i());
            } else {
                if (n2Var.f6908u.b().Y1() == 1) {
                    startStreamFromExternalLaunchers(media, media.y0().get(0).i(), media.y0().get(0).g(), media.y0().get(0));
                    return;
                }
                t8.u.R((FragmentActivity) n2Var.f6910w, media, media.y0().get(0).i(), media.y0().get(0));
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
        
            if (r6.equals("anime") == false) goto L8;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void o(java.lang.String r4, com.movieblast.data.local.entity.Media r5, java.lang.String r6) {
            /*
                r3 = this;
                r0 = 1
                c7.n2$a$g r1 = new c7.n2$a$g
                r1.<init>(r4, r6, r5)
                com.unity3d.ads.UnityAds.load(r4, r1)
                c7.n2 r4 = c7.n2.this
                h7.e r1 = r4.f6908u
                n5.b r1 = r1.b()
                java.lang.String r1 = r1.f1()
                if (r1 == 0) goto L78
                h7.e r1 = r4.f6908u
                java.lang.String r2 = "adblocker"
                boolean r1 = android.support.v4.media.session.i.s(r1, r2)
                if (r1 != 0) goto L78
                android.content.Context r4 = r4.f6910w
                x5.b.c(r4)
                r4 = -1
                int r1 = r6.hashCode()
                switch(r1) {
                    case -315615134: goto L4f;
                    case 92962932: goto L46;
                    case 104087344: goto L3b;
                    case 109326716: goto L30;
                    default: goto L2e;
                }
            L2e:
                r0 = r4
                goto L59
            L30:
                java.lang.String r0 = "serie"
                boolean r0 = r6.equals(r0)
                if (r0 != 0) goto L39
                goto L2e
            L39:
                r0 = 3
                goto L59
            L3b:
                java.lang.String r0 = "movie"
                boolean r0 = r6.equals(r0)
                if (r0 != 0) goto L44
                goto L2e
            L44:
                r0 = 2
                goto L59
            L46:
                java.lang.String r1 = "anime"
                boolean r1 = r6.equals(r1)
                if (r1 != 0) goto L59
                goto L2e
            L4f:
                java.lang.String r0 = "streaming"
                boolean r0 = r6.equals(r0)
                if (r0 != 0) goto L58
                goto L2e
            L58:
                r0 = 0
            L59:
                switch(r0) {
                    case 0: goto L74;
                    case 1: goto L70;
                    case 2: goto L6c;
                    case 3: goto L68;
                    default: goto L5c;
                }
            L5c:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "Unexpected value: "
                java.lang.String r5 = r5.concat(r6)
                r4.<init>(r5)
                throw r4
            L68:
                r3.m(r5)
                goto L83
            L6c:
                r3.k(r5)
                goto L83
            L70:
                r3.l(r5)
                goto L83
            L74:
                r3.n(r5)
                goto L83
            L78:
                android.content.Context r4 = r4.f6910w
                java.lang.String r5 = "Loading ad, please wait..."
                android.widget.Toast r4 = android.widget.Toast.makeText(r4, r5, r0)
                r4.show()
            L83:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: c7.n2.a.o(java.lang.String, com.movieblast.data.local.entity.Media, java.lang.String):void");
        }

        public final void p(Media media, String str) {
            MediaMetadata mediaMetadata = new MediaMetadata(1);
            mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", media.p0());
            n2 n2Var = n2.this;
            mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", n2Var.f6901m);
            mediaMetadata.j1(new WebImage(0, 0, Uri.parse(media.U())));
            MediaInfo.Builder builder = new MediaInfo.Builder(str);
            builder.b(2);
            builder.f33661c = mediaMetadata;
            MediaInfo a10 = builder.a();
            CastSession i2 = a7.h.i(n2Var.f6910w);
            if (i2 == null || !i2.c()) {
                vt.a.a("FeaturedAdapter").h("showQueuePopup(): not connected to a cast device", new Object[0]);
                return;
            }
            RemoteMediaClient j10 = i2.j();
            if (j10 == null) {
                vt.a.a("FeaturedAdapter").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
                return;
            }
            s7.a b10 = s7.a.b(n2Var.f6910w);
            PopupMenu popupMenu = new PopupMenu(n2Var.f6910w, this.f6915b.f75196b);
            popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
            popupMenu.setOnMenuItemClickListener(new v1(this, a10, 0, j10));
            popupMenu.show();
        }

        public final void q(Media media, String str, int i2) {
            Iterator<Genre> it = media.G().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                n2 n2Var = n2.this;
                if (!hasNext) {
                    Intent intent = new Intent(n2Var.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                    intent.putExtra("easyplex_media_key", k5.a.c(media.getId(), null, media.y0().get(i2).l(), "0", media.p0(), str, media.q(), null, null, null, null, null, null, null, null, null, Integer.valueOf(media.V()), media.y0().get(i2).g(), media.K(), media.U(), media.H().intValue(), media.i0().intValue(), n2Var.E, null, media.C0(), media.y0().get(i2).c(), media.y0().get(i2).b(), media.y0().get(i2).a()));
                    intent.putExtra("movie", media);
                    n2Var.f6910w.startActivity(intent);
                    t8.i.b(media, n2Var.f6907t, n2Var.f6912y, n2Var.E, n2Var.f6909v, n2Var.f6908u);
                    return;
                }
                n2Var.E = it.next().getName();
            }
        }

        public final void r(String str) {
            n2 n2Var = n2.this;
            Intent intent = new Intent(n2Var.f6910w, (Class<?>) EmbedActivity.class);
            intent.putExtra("link", str);
            n2Var.f6910w.startActivity(intent);
        }

        public final void startStreamFromExternalLaunchers(final Media media, final String str, final int i2, final o5.a aVar) {
            final Dialog dialog = new Dialog(n2.this.f6910w);
            WindowManager.LayoutParams g2 = a6.j0.g(a6.b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
            a6.k0.o(dialog, g2);
            g2.gravity = 80;
            g2.width = -1;
            g2.height = -1;
            LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
            LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
            LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
            LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
            linearLayout.setOnClickListener(new w1(this, str, media, aVar, dialog));
            linearLayout2.setOnClickListener(new m1(this, str, media, aVar, dialog));
            linearLayout4.setOnClickListener(new n1(1, dialog, this, media, str));
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: c7.x1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    n2.a aVar2 = n2.a.this;
                    aVar2.getClass();
                    Media media2 = media;
                    String U = media2.U();
                    String name = media2.getName();
                    n2 n2Var = n2.this;
                    Intent intent = new Intent(n2Var.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                    String id2 = media2.getId();
                    o5.a aVar3 = aVar;
                    intent.putExtra("easyplex_media_key", k5.a.c(id2, null, null, "streaming", name, str, U, null, null, null, null, null, null, null, null, null, null, i2, null, null, 0, 0, null, null, 0.0f, aVar3.c(), aVar3.b(), aVar3.a()));
                    intent.putExtra("movie", media2);
                    n2Var.f6910w.startActivity(intent);
                    dialog.hide();
                }
            });
            dialog.show();
            dialog.getWindow().setAttributes(g2);
            dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.b0(dialog, 4));
            dialog.show();
            dialog.getWindow().setAttributes(g2);
        }

        public class c implements rm.h<Media> {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Featured f6941b;

            public c(Featured featured) {
                this.f6941b = featured;
            }

            @Override // rm.h
            public final void onError(Throwable th2) {
                t8.d.e(n2.this.f6910w);
            }

            @Override // rm.h
            public final void onNext(Media media) {
                Media media2 = media;
                a aVar = a.this;
                int F0 = n2.this.f6908u.b().F0();
                m6 m6Var = aVar.f6915b;
                n2 n2Var = n2.this;
                Featured featured = this.f6941b;
                if (F0 == 1 && n2Var.f6911x.b().a() != null) {
                    if (n2Var.f6904q) {
                        r5.k kVar = n2Var.f6913z;
                        kVar.f74021a.t0(String.valueOf(featured.s())).f(jn.a.f68261c).d(qm.b.a()).b(new s2(this));
                        m6Var.f75198d.setImageResource(R.drawable.add_from_queue);
                        return;
                    }
                    vt.a.f80298a.e("Added To Watchlist", new Object[0]);
                    r5.k kVar2 = n2Var.f6913z;
                    kVar2.f74021a.e(String.valueOf(featured.s())).f(jn.a.f68261c).d(qm.b.a()).b(new t2(this));
                    m6Var.f75198d.setImageResource(R.drawable.ic_in_favorite);
                    return;
                }
                r5.m mVar = n2Var.f6912y;
                boolean b10 = mVar.f74030a.b(Integer.parseInt(String.valueOf(featured.s())));
                sm.a aVar2 = n2Var.B;
                if (b10) {
                    vt.a.f80298a.e("Removed From Watchlist", new Object[0]);
                    a6.j0.q(new ym.a(new r2(0, this, media2)), jn.a.f68260b, aVar2);
                    m6Var.f75198d.setImageResource(R.drawable.add_from_queue);
                    m6Var.f.setText(n2Var.f6910w.getText(R.string.add_to_my_list_player));
                    Toast.makeText(n2Var.f6910w, "Removed From Watchlist", 0).show();
                    return;
                }
                vt.a.f80298a.e("Added To Watchlist", new Object[0]);
                a6.j0.q(new ym.a(new androidx.privacysandbox.ads.adservices.java.internal.a(1, this, media2)), jn.a.f68260b, aVar2);
                m6Var.f75198d.setImageResource(R.drawable.ic_in_favorite);
                m6Var.f.setText(n2Var.f6910w.getText(R.string.added_mylist));
                Toast.makeText(n2Var.f6910w, "Added To Watchlist", 0).show();
            }

            @Override // rm.h
            public final void onComplete() {
            }

            @Override // rm.h
            public final void a(@NotNull sm.b bVar) {
            }
        }

        public class d implements rm.h<k5.b> {
            public d() {
            }

            @Override // rm.h
            public final void onNext(@NotNull k5.b bVar) {
                Toast.makeText(n2.this.f6910w, "Removed From Watchlist", 0).show();
            }

            @Override // rm.h
            public final void onComplete() {
            }

            @Override // rm.h
            public final void a(@NotNull sm.b bVar) {
            }

            @Override // rm.h
            public final void onError(@NotNull Throwable th2) {
            }
        }

        public class e implements rm.h<k5.b> {
            public e() {
            }

            @Override // rm.h
            public final void onNext(@NotNull k5.b bVar) {
                Toast.makeText(n2.this.f6910w, "Removed From Watchlist", 0).show();
            }

            @Override // rm.h
            public final void onComplete() {
            }

            @Override // rm.h
            public final void a(@NotNull sm.b bVar) {
            }

            @Override // rm.h
            public final void onError(@NotNull Throwable th2) {
            }
        }

        public class g implements IUnityAdsLoadListener {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f6946b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f6947c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Media f6948d;

            public g(String str, String str2, Media media) {
                this.f6946b = str;
                this.f6947c = str2;
                this.f6948d = media;
            }

            @Override // com.unity3d.ads.IUnityAdsLoadListener
            public final void onUnityAdsAdLoaded(String str) {
                UnityAds.show((BaseActivity) n2.this.f6910w, this.f6946b, new C0057a());
            }

            @Override // com.unity3d.ads.IUnityAdsLoadListener
            public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
                a6.j0.p("Ad load failed: ", str2, "FeaturedAdapter");
                a aVar = a.this;
                if (n2.this.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2.this.f6908u, "adblocker")) {
                    return;
                }
                a.e(aVar);
            }

            /* renamed from: c7.n2$a$g$a, reason: collision with other inner class name */
            public class C0057a implements IUnityAdsShowListener {
                public C0057a() {
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
                    g gVar = g.this;
                    if (n2.this.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2.this.f6908u, "adblocker")) {
                        return;
                    }
                    x5.b.c(n2.this.f6910w);
                    String str2 = gVar.f6947c;
                    str2.getClass();
                    switch (str2) {
                        case "streaming":
                            a.this.n(gVar.f6948d);
                            return;
                        case "anime":
                            a.this.l(gVar.f6948d);
                            return;
                        case "movie":
                            a.this.k(gVar.f6948d);
                            return;
                        case "serie":
                            a.this.m(gVar.f6948d);
                            return;
                        default:
                            throw new IllegalStateException("Unexpected value: " + gVar.f6947c);
                    }
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
                    a6.j0.p("Ad show failed: ", str2, "FeaturedAdapter");
                    g gVar = g.this;
                    if (n2.this.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2.this.f6908u, "adblocker")) {
                        return;
                    }
                    a.e(a.this);
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowClick(String str) {
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowStart(String str) {
                }
            }
        }
    }
}
