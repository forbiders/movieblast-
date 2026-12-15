package l8;

import a6.a3;
import a6.b3;
import a6.j2;
import a6.r3;
import a6.w2;
import a6.z2;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.CountDownTimer;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.PopupMenu;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.ProxyConfig;
import c7.i4;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.wx;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.appodeal.ads.Appodeal;
import com.facebook.ads.InterstitialAd;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.common.images.WebImage;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kaopiz.kprogresshud.d;
import com.movieblast.R;
import com.movieblast.data.local.entity.Download;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.media.Resume;
import com.movieblast.ui.downloadmanager.ui.adddownload.AddInitParams;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.ui.seriedetails.SerieDetailsActivity;
import com.movieblast.util.NativeUtils;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Vungle;
import java.util.ArrayList;
import java.util.List;
import l8.k;
import s5.h7;

/* loaded from: classes7.dex */
public final class k extends RecyclerView.Adapter<b> {
    public final h7.e A;
    public final Context B;
    public RewardedAd C;
    public final r5.m E;
    public final h7.d F;
    public final h7.g G;
    public i1.b H;
    public final String I;
    public e6.b J;
    public final t8.b K;
    public final com.kaopiz.kprogresshud.d M;

    /* renamed from: i, reason: collision with root package name */
    public com.wortise.res.rewarded.RewardedAd f69301i;

    /* renamed from: j, reason: collision with root package name */
    public MaxRewardedAd f69302j;
    public CountDownTimer k;

    /* renamed from: m, reason: collision with root package name */
    public List<h5.a> f69304m;
    public final String n;

    /* renamed from: o, reason: collision with root package name */
    public final String f69305o;

    /* renamed from: p, reason: collision with root package name */
    public final String f69306p;

    /* renamed from: q, reason: collision with root package name */
    public Download f69307q;

    /* renamed from: r, reason: collision with root package name */
    public final Media f69308r;

    /* renamed from: s, reason: collision with root package name */
    public final String f69309s;

    /* renamed from: u, reason: collision with root package name */
    public final String f69311u;

    /* renamed from: v, reason: collision with root package name */
    public final String f69312v;

    /* renamed from: w, reason: collision with root package name */
    public final int f69313w;

    /* renamed from: x, reason: collision with root package name */
    public final String f69314x;

    /* renamed from: y, reason: collision with root package name */
    public final SharedPreferences f69315y;

    /* renamed from: z, reason: collision with root package name */
    public final h7.c f69316z;

    /* renamed from: l, reason: collision with root package name */
    public boolean f69303l = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f69310t = false;
    public final sm.a D = new sm.a();
    public boolean L = false;

    public class a extends RewardedAdLoadCallback {
        public a() {
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
            k kVar = k.this;
            kVar.C = null;
            kVar.getClass();
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public final void onAdLoaded(@NonNull RewardedAd rewardedAd) {
            k kVar = k.this;
            kVar.getClass();
            kVar.C = rewardedAd;
        }
    }

    public k(String str, String str2, String str3, String str4, SharedPreferences sharedPreferences, h7.c cVar, h7.e eVar, r5.m mVar, String str5, int i2, h7.g gVar, Context context, String str6, Media media, String str7, String str8, t8.b bVar, h7.d dVar) {
        this.f69305o = str;
        this.f69306p = str2;
        this.f69309s = str3;
        this.f69315y = sharedPreferences;
        this.f69316z = cVar;
        this.A = eVar;
        this.f69311u = str4;
        this.f69312v = str5;
        this.f69313w = i2;
        this.G = gVar;
        this.E = mVar;
        this.f69314x = str6;
        this.B = context;
        this.f69308r = media;
        this.I = str7;
        this.n = str8;
        this.K = bVar;
        this.F = dVar;
        com.kaopiz.kprogresshud.d a10 = com.kaopiz.kprogresshud.d.a(context);
        a10.d();
        a10.c();
        d.a aVar = a10.f53278a;
        aVar.setCancelable(false);
        aVar.setOnCancelListener(null);
        a10.f = 1;
        a10.f53280c = 1;
        a10.f53279b = 0.8f;
        this.M = a10;
    }

    public static void c(k kVar, h5.a aVar) {
        int z12 = kVar.A.b().z1();
        Context context = kVar.B;
        if (z12 == 1) {
            if (aVar.a() == null || aVar.a().isEmpty()) {
                t8.d.d(context, context.getString(R.string.about_no_stream_download));
                return;
            } else {
                kVar.g(aVar, aVar.a());
                return;
            }
        }
        if (aVar.q() != null && !aVar.q().isEmpty()) {
            kVar.g(aVar, aVar.q());
            return;
        }
        String string = context.getString(R.string.about_no_stream_download);
        Dialog f = a3.f(context, 1, R.layout.dialog_about_no_download_episode, true);
        WindowManager.LayoutParams g2 = a6.j0.g(f.getWindow(), 0);
        a6.k0.o(f, g2);
        g2.width = -2;
        g2.height = -2;
        ((TextView) f.findViewById(R.id.download_message)).setText(string);
        f.findViewById(R.id.bt_getcode).setOnClickListener(new b7.p0(f, 9));
        f.findViewById(R.id.bt_close).setOnClickListener(new j2(f, 8));
        f.show();
        f.getWindow().setAttributes(g2);
    }

    public final void d() {
        if (this.C == null) {
            AdRequest build = new AdRequest.Builder().build();
            RewardedAd.load(this.B, this.A.b().r(), build, new a());
        }
    }

    public final void e(h5.a aVar, String str, h5.b bVar) {
        Dialog dialog = new Dialog(this.B);
        WindowManager.LayoutParams g2 = a6.j0.g(b3.d(dialog, 1, R.layout.dialog_download_options, false), 0);
        a6.k0.o(dialog, g2);
        g2.gravity = 80;
        g2.width = -1;
        g2.height = -1;
        LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.withAdm);
        LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.withApp);
        LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.with1DM);
        linearLayout.setOnClickListener(new c7.h(this, str, aVar, dialog, 2));
        linearLayout3.setOnClickListener(new c7.i(this, str, aVar, dialog, 3));
        linearLayout2.setOnClickListener(new l8.b(this, aVar, str, bVar, dialog));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
        dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.c1(dialog, 11));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
    }

    public final void f(h5.a aVar, String str, h5.b bVar) {
        String str2 = "S0" + this.f69306p + ExifInterface.LONGITUDE_EAST + aVar.e() + " : " + aVar.k();
        FragmentManager supportFragmentManager = ((FragmentActivity) this.B).getSupportFragmentManager();
        if (((t6.i) supportFragmentManager.findFragmentByTag("add_download_dialog")) == null) {
            Intent intent = ((FragmentActivity) this.B).getIntent();
            AddInitParams addInitParams = intent != null ? (AddInitParams) intent.getParcelableExtra("init_params") : null;
            if (addInitParams == null) {
                addInitParams = new AddInitParams();
            }
            String str3 = "S0" + this.f69306p + ExifInterface.LONGITUDE_EAST + aVar.e() + " : " + aVar.k();
            String str4 = "S0" + this.f69306p + ExifInterface.LONGITUDE_EAST + aVar.e() + "_" + aVar.k();
            i6.d c2 = g6.d.c(this.B);
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.B);
            if (addInitParams.f57707b == null) {
                addInitParams.f57707b = str;
            }
            if (addInitParams.f57708c == null) {
                addInitParams.f57708c = str4.replaceAll("[^a-zA-Z0-9_-]", "");
            }
            if (addInitParams.f57711i == null) {
                addInitParams.f57711i = "1";
            }
            if (bVar.G() == null || bVar.G().isEmpty()) {
                addInitParams.f = t8.c.f78943d;
            } else if (addInitParams.f == null) {
                addInitParams.f = bVar.G();
            }
            if (bVar.y() != null && !bVar.y().isEmpty() && addInitParams.f57710g == null) {
                addInitParams.f57710g = bVar.y();
            }
            if (addInitParams.f57712j == null) {
                addInitParams.f57712j = String.valueOf(aVar.i());
            }
            if (addInitParams.k == null) {
                addInitParams.k = this.f69308r.getName() + " : " + str3;
            }
            if (addInitParams.f57713l == null) {
                addInitParams.f57713l = aVar.o();
            }
            if (addInitParams.h == null) {
                addInitParams.h = Uri.parse(c2.e());
            }
            if (addInitParams.n == null) {
                addInitParams.n = Boolean.valueOf(defaultSharedPreferences.getBoolean(this.B.getString(R.string.add_download_retry_flag), true));
            }
            if (addInitParams.f57715o == null) {
                addInitParams.f57715o = Boolean.valueOf(defaultSharedPreferences.getBoolean(this.B.getString(R.string.add_download_replace_file_flag), false));
            }
            if (addInitParams.f57714m == null) {
                addInitParams.f57714m = Boolean.valueOf(defaultSharedPreferences.getBoolean(this.B.getString(R.string.add_download_unmetered_only_flag), false));
            }
            if (this.A.b().f1() != null && android.support.v4.media.session.i.s(this.A, "threads")) {
                addInitParams.f57716p = Integer.valueOf(Integer.parseInt(this.A.b().E()));
            } else if (!android.support.v4.media.session.i.s(this.A, "jio")) {
                addInitParams.f57716p = 1;
            } else if (x5.e.f80623b && x5.e.f80622a) {
                addInitParams.f57716p = Integer.valueOf(Integer.parseInt(this.A.b().E()));
            } else {
                addInitParams.f57716p = 1;
            }
            t6.i.n(addInitParams).show(supportFragmentManager, "add_download_dialog");
        }
        Download download = new Download(String.valueOf(aVar.i()), String.valueOf(aVar.i()), aVar.o(), str2, "");
        this.f69307q = download;
        download.c1(String.valueOf(aVar.i()));
        this.f69307q.o1(this.f69314x);
        this.f69307q.A1(str2);
        this.f69307q.k1(str2);
        this.f69307q.F0(aVar.o());
        this.f69307q.f57406x0 = aVar.e();
        Download download2 = this.f69307q;
        download2.f57405w0 = this.f69309s;
        download2.f57407y0 = 0;
        download2.f57399q0 = "1";
        download2.B1(this.f69305o);
        this.f69307q.f57394l0 = String.valueOf(aVar.i());
        this.f69307q.f57408z0 = aVar.k();
        this.f69307q.D0 = String.valueOf(aVar.i());
        Download download3 = this.f69307q;
        download3.C0 = this.f69305o;
        download3.B0 = this.f69312v;
        download3.m1(aVar.l());
        Download download4 = this.f69307q;
        download4.A0 = this.f69306p;
        download4.f57405w0 = this.f69309s;
        download4.f57404v0 = this.f69311u;
        download4.d1(this.n);
        this.f69307q.p1(this.f69313w);
        this.f69307q.b1(aVar.h());
        this.f69307q.Z0(aVar.g());
        this.f69307q.v1(aVar.n());
        Download download5 = this.f69307q;
        download5.f57396n0 = this.I;
        download5.m1(this.f69308r.S());
        a6.j0.q(new ym.a(new androidx.paging.h(this, 9)), jn.a.f68260b, this.D);
    }

    @SuppressLint({"StaticFieldLeak"})
    public final void g(h5.a aVar, List<h5.b> list) {
        String[] strArr = new String[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            strArr[i2] = this.A.b().A0() == 1 ? list.get(i2).D() + " - " + list.get(i2).A() : list.get(i2).D();
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.B, R.style.MyAlertDialogTheme);
        builder.setTitle(R.string.select_quality);
        builder.setCancelable(true);
        builder.setItems(strArr, new l8.a(this, list, 0, aVar));
        builder.show();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<h5.a> list = this.f69304m;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull b bVar, final int i2) {
        final b bVar2 = bVar;
        k kVar = k.this;
        ObservableField<Boolean> observableField = kVar.K.f78936c;
        h7.e eVar = kVar.A;
        observableField.set(Boolean.valueOf(eVar.b().q0() == 1));
        final h5.a aVar = kVar.f69304m.get(i2);
        if (aVar.o() == null) {
            aVar.t(eVar.b().W());
        }
        boolean z2 = kVar.f69310t;
        SharedPreferences sharedPreferences = kVar.f69315y;
        Context context = kVar.B;
        if (!z2) {
            String a02 = eVar.b().a0();
            if (context.getString(R.string.wortise).equals(a02)) {
                com.wortise.res.rewarded.RewardedAd rewardedAd = new com.wortise.res.rewarded.RewardedAd(context, eVar.b().q2());
                kVar.f69301i = rewardedAd;
                rewardedAd.loadAd();
            } else if (context.getString(R.string.vungle).equals(a02)) {
                Vungle.loadAd(eVar.b().f2(), new y());
            } else if (context.getString(R.string.applovin).equals(a02)) {
                MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(eVar.b().F(), (SerieDetailsActivity) context);
                kVar.f69302j = maxRewardedAd;
                maxRewardedAd.loadAd();
            }
            kVar.f69310t = true;
            if (sharedPreferences.getString(c8.d.a(), c8.d.b()).equals(c8.d.b())) {
                ((SerieDetailsActivity) context).finish();
            }
            kVar.d();
        }
        int w12 = eVar.b().w1();
        h7 h7Var = bVar2.f69318b;
        if (w12 == 1) {
            h7Var.f74988j.setVisibility(8);
            h7Var.f74984c.setVisibility(8);
        }
        kVar.f69307q = new Download(String.valueOf(aVar.i()), String.valueOf(aVar.i()), aVar.o(), kVar.f69312v + " : S0" + kVar.f69306p + ExifInterface.LONGITUDE_EAST + aVar.e() + " : " + aVar.k(), aVar.j());
        t8.u.G(context, aVar.o(), h7Var.f);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(aVar.e());
        sb2.append(" - ");
        sb2.append(aVar.k());
        h7Var.f74987i.setText(sb2.toString());
        h7Var.h.setText(aVar.l());
        int u12 = eVar.b().u1();
        r5.m mVar = kVar.E;
        if (u12 != 1) {
            mVar.f74036j.p1(String.valueOf(aVar.i()), eVar.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new c0(bVar2, aVar));
        } else if (sharedPreferences.getBoolean("main_account", false)) {
            mVar.f74035i.c(aVar.i().intValue()).observe((SerieDetailsActivity) context, new b7.v0(1, bVar2, aVar));
        } else {
            int r12 = eVar.b().r1();
            h7.c cVar = kVar.f69316z;
            mVar.f74035i.d(aVar.i().intValue(), (r12 == 1 ? cVar.b().b() : cVar.c().x()).intValue()).observe((SerieDetailsActivity) context, new b7.g(2, bVar2, aVar));
        }
        h7Var.f74985d.setOnClickListener(new w2(bVar2, aVar, i2, 1));
        int q02 = eVar.b().q0();
        ImageButton imageButton = h7Var.f74984c;
        if (q02 == 0) {
            imageButton.setImageResource(R.drawable.ic_notavailable);
        }
        imageButton.setOnClickListener(new i4(bVar2, aVar, i2, 1));
        h7Var.f74988j.setOnClickListener(new View.OnClickListener() { // from class: l8.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final k.b bVar3 = k.b.this;
                bVar3.getClass();
                PopupMenu popupMenu = new PopupMenu(view.getContext(), view);
                popupMenu.inflate(R.menu.episode_item_popup);
                popupMenu.getMenu().findItem(R.id.episode_comments).setVisible(k.this.A.b().n0() != 0);
                popupMenu.setForceShowIcon(true);
                final h5.a aVar2 = aVar;
                final int i10 = i2;
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: l8.s
                    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        AppCompatRatingBar appCompatRatingBar;
                        WindowManager.LayoutParams layoutParams;
                        TextView textView;
                        ImageView imageView;
                        TextView textView2;
                        TextView textView3;
                        Dialog dialog;
                        TextView textView4;
                        Context context2;
                        final k.b bVar4 = k.b.this;
                        bVar4.getClass();
                        int itemId = menuItem.getItemId();
                        final h5.a aVar3 = aVar2;
                        k kVar2 = k.this;
                        if (itemId != R.id.play_menu) {
                            if (itemId == R.id.report_menu) {
                                Dialog dialog2 = new Dialog(kVar2.B);
                                WindowManager.LayoutParams g2 = a6.j0.g(b3.d(dialog2, 1, R.layout.dialog_report, false), 0);
                                a6.k0.o(dialog2, g2);
                                g2.gravity = 80;
                                g2.width = -1;
                                g2.height = -1;
                                EditText editText = (EditText) dialog2.findViewById(R.id.et_post);
                                TextView textView5 = (TextView) dialog2.findViewById(R.id.movietitle);
                                ImageView imageView2 = (ImageView) dialog2.findViewById(R.id.image_movie_poster);
                                String str = kVar2.f69312v + " : S0" + kVar2.f69306p + ExifInterface.LONGITUDE_EAST + aVar3.e() + " : " + aVar3.k();
                                textView5.setText(str);
                                t8.u.D(kVar2.B, aVar3.o(), imageView2);
                                dialog2.findViewById(R.id.bt_close).setOnClickListener(new a6.v0(dialog2, 7));
                                dialog2.findViewById(R.id.view_report).setOnClickListener(new r3(bVar4, editText, str, dialog2, 5));
                                dialog2.show();
                                dialog2.getWindow().setAttributes(g2);
                                dialog2.findViewById(R.id.bt_close).setOnClickListener(new b7.i0(dialog2, 8));
                                dialog2.show();
                                dialog2.getWindow().setAttributes(g2);
                                return true;
                            }
                            if (itemId != R.id.episode_comments) {
                                return true;
                            }
                            String a10 = kVar2.G.b().a();
                            Context context3 = kVar2.B;
                            if (a10 == null) {
                                Toast.makeText(context3, "You need to login to able to add a comment !", 0).show();
                                return true;
                            }
                            Integer i11 = aVar3.i();
                            kVar2.J = new e6.b();
                            Dialog f = a3.f(context3, 1, R.layout.dialog_comments, false);
                            WindowManager.LayoutParams g9 = a6.j0.g(f.getWindow(), 0);
                            a6.k0.o(f, g9);
                            g9.width = -1;
                            g9.height = -1;
                            g9.gravity = 80;
                            TextView textView6 = (TextView) f.findViewById(R.id.comment_total);
                            FloatingActionButton floatingActionButton = (FloatingActionButton) f.findViewById(R.id.add_comment_btn);
                            EditText editText2 = (EditText) f.findViewById(R.id.comment_message);
                            LinearLayout linearLayout = (LinearLayout) f.findViewById(R.id.no_comment_found);
                            RecyclerView recyclerView = (RecyclerView) f.findViewById(R.id.rv_comments);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.setNestedScrollingEnabled(false);
                            recyclerView.setLayoutManager(new LinearLayoutManager(context3, 1, false));
                            recyclerView.addItemDecoration(new t8.o(1, t8.u.h(context3, 0)));
                            kVar2.J.f64338m = new wx(6, kVar2, i11);
                            kVar2.E.f74036j.q0(i11.intValue(), kVar2.A.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new f(kVar2, recyclerView, linearLayout, textView6, floatingActionButton, editText2, i11));
                            f.show();
                            f.getWindow().setAttributes(g9);
                            f.findViewById(R.id.bt_close).setOnClickListener(new b7.i0(f, 7));
                            f.show();
                            f.getWindow().setAttributes(g9);
                            return true;
                        }
                        final Dialog dialog3 = new Dialog(kVar2.B);
                        WindowManager.LayoutParams g10 = a6.j0.g(b3.d(dialog3, 1, R.layout.dialog_mini_play, false), 0);
                        a6.k0.o(dialog3, g10);
                        g10.gravity = 80;
                        g10.width = -1;
                        g10.height = -1;
                        TextView textView7 = (TextView) dialog3.findViewById(R.id.text_view_video_next_release_date);
                        TextView textView8 = (TextView) dialog3.findViewById(R.id.text_overview_label);
                        AppCompatRatingBar appCompatRatingBar2 = (AppCompatRatingBar) dialog3.findViewById(R.id.rating_bar);
                        TextView textView9 = (TextView) dialog3.findViewById(R.id.view_movie_rating);
                        ImageView imageView3 = (ImageView) dialog3.findViewById(R.id.next_cover_media);
                        final ProgressBar progressBar = (ProgressBar) dialog3.findViewById(R.id.resume_progress_bar);
                        TextView textView10 = (TextView) dialog3.findViewById(R.id.epResumeTitle);
                        TextView textView11 = (TextView) dialog3.findViewById(R.id.mseason);
                        final TextView textView12 = (TextView) dialog3.findViewById(R.id.timeRemaning);
                        final LinearLayout linearLayout2 = (LinearLayout) dialog3.findViewById(R.id.resumePlayProgress);
                        final LinearLayout linearLayout3 = (LinearLayout) dialog3.findViewById(R.id.resumeLinear);
                        Button button = (Button) dialog3.findViewById(R.id.PlayButtonIcon);
                        ((ImageView) dialog3.findViewById(R.id.episodeDownload)).setOnClickListener(new com.applovin.impl.mediation.debugger.ui.testmode.c(bVar4, 7));
                        final int i12 = i10;
                        button.setOnClickListener(new View.OnClickListener() { // from class: l8.l
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                k.b bVar5 = bVar4;
                                bVar5.getClass();
                                h5.a aVar4 = aVar3;
                                if (aVar4.d() != 1) {
                                    Context context4 = k.this.B;
                                    Toast.makeText(context4, context4.getString(R.string.stream_is_currently_not_available_for_this_media), 0).show();
                                } else {
                                    bVar5.c(aVar4, i12);
                                    dialog3.dismiss();
                                }
                            }
                        });
                        h7.e eVar2 = kVar2.A;
                        int w13 = eVar2.b().w1();
                        Context context4 = kVar2.B;
                        if (w13 == 1) {
                            h7 h7Var2 = bVar4.f69318b;
                            h7Var2.f74988j.setVisibility(8);
                            h7Var2.f74984c.setVisibility(8);
                            appCompatRatingBar = appCompatRatingBar2;
                            layoutParams = g10;
                            textView = textView10;
                            imageView = imageView3;
                            textView2 = textView8;
                            textView3 = textView11;
                            dialog = dialog3;
                            textView4 = textView9;
                            context2 = context4;
                        } else {
                            boolean z3 = kVar2.f69315y.getBoolean("main_account", false);
                            r5.m mVar2 = kVar2.E;
                            if (z3) {
                                layoutParams = g10;
                                dialog = dialog3;
                                textView2 = textView8;
                                imageView = imageView3;
                                textView3 = textView11;
                                textView = textView10;
                                textView4 = textView9;
                                context2 = context4;
                                mVar2.f74035i.c(aVar3.i().intValue()).observe((SerieDetailsActivity) context4, new Observer() { // from class: l8.o
                                    @Override // androidx.lifecycle.Observer
                                    public final void onChanged(Object obj) {
                                        Resume resume = (Resume) obj;
                                        k.b bVar5 = k.b.this;
                                        h7 h7Var3 = bVar5.f69318b;
                                        ProgressBar progressBar2 = progressBar;
                                        LinearLayout linearLayout4 = linearLayout2;
                                        TextView textView13 = textView12;
                                        LinearLayout linearLayout5 = linearLayout3;
                                        if (resume == null) {
                                            h7Var3.f74986g.setVisibility(8);
                                            progressBar2.setProgress(0);
                                            progressBar2.setVisibility(8);
                                            linearLayout4.setVisibility(8);
                                            textView13.setVisibility(8);
                                            linearLayout5.setVisibility(8);
                                            return;
                                        }
                                        if (resume.w() == null || resume.s() == null || !resume.w().equals(String.valueOf(aVar3.i())) || !t8.u.p(k.this.B).equals(resume.q())) {
                                            progressBar2.setProgress(0);
                                            progressBar2.setVisibility(8);
                                            textView13.setVisibility(8);
                                            linearLayout4.setVisibility(8);
                                            linearLayout5.setVisibility(8);
                                            return;
                                        }
                                        h7Var3.f74986g.setVisibility(0);
                                        progressBar2.setVisibility(0);
                                        linearLayout4.setVisibility(0);
                                        progressBar2.setProgress((int) ((resume.s().intValue() * 100.0d) / resume.r().intValue()));
                                        textView13.setText(t8.u.l(a6.n0.f(resume, resume.r().intValue()), true));
                                        textView13.setVisibility(0);
                                        linearLayout5.setVisibility(0);
                                    }
                                });
                                appCompatRatingBar = appCompatRatingBar2;
                            } else {
                                appCompatRatingBar = appCompatRatingBar2;
                                layoutParams = g10;
                                textView = textView10;
                                imageView = imageView3;
                                textView2 = textView8;
                                textView3 = textView11;
                                dialog = dialog3;
                                textView4 = textView9;
                                context2 = context4;
                                int r13 = eVar2.b().r1();
                                h7.c cVar2 = kVar2.f69316z;
                                mVar2.f74035i.d(aVar3.i().intValue(), (r13 == 1 ? cVar2.b().b() : cVar2.c().x()).intValue()).observe((SerieDetailsActivity) context2, new Observer() { // from class: l8.p
                                    @Override // androidx.lifecycle.Observer
                                    public final void onChanged(Object obj) {
                                        Resume resume = (Resume) obj;
                                        k.b bVar5 = k.b.this;
                                        h7 h7Var3 = bVar5.f69318b;
                                        ProgressBar progressBar2 = progressBar;
                                        LinearLayout linearLayout4 = linearLayout2;
                                        TextView textView13 = textView12;
                                        LinearLayout linearLayout5 = linearLayout3;
                                        if (resume == null) {
                                            h7Var3.f74986g.setVisibility(8);
                                            progressBar2.setProgress(0);
                                            progressBar2.setVisibility(8);
                                            linearLayout4.setVisibility(8);
                                            textView13.setVisibility(8);
                                            linearLayout5.setVisibility(8);
                                            return;
                                        }
                                        if (resume.w() == null || resume.s() == null || !resume.w().equals(String.valueOf(aVar3.i())) || !t8.u.p(k.this.B).equals(resume.q())) {
                                            progressBar2.setProgress(0);
                                            progressBar2.setVisibility(8);
                                            textView13.setVisibility(8);
                                            linearLayout4.setVisibility(8);
                                            linearLayout5.setVisibility(8);
                                            return;
                                        }
                                        h7Var3.f74986g.setVisibility(0);
                                        progressBar2.setVisibility(0);
                                        linearLayout4.setVisibility(0);
                                        progressBar2.setProgress((int) ((resume.s().intValue() * 100.0d) / resume.r().intValue()));
                                        textView13.setText(t8.u.l(a6.n0.f(resume, resume.r().intValue()), true));
                                        textView13.setVisibility(0);
                                        linearLayout5.setVisibility(0);
                                    }
                                });
                            }
                        }
                        textView7.setText(aVar3.k());
                        appCompatRatingBar.setRating(Float.parseFloat(aVar3.r()) / 2.0f);
                        textView4.setText(String.valueOf(aVar3.r()));
                        textView.setText(aVar3.k());
                        textView3.setText("Seasons: " + kVar2.f69306p);
                        textView7.setText(aVar3.k());
                        textView2.setText(aVar3.l());
                        ((t8.h) com.bumptech.glide.c.f(context2)).s(aVar3.o()).a0().X(f0.j.f64757a).N(imageView);
                        Dialog dialog4 = dialog;
                        dialog4.findViewById(R.id.bt_close).setOnClickListener(new b7.j(dialog4, 5));
                        dialog4.show();
                        dialog4.getWindow().setAttributes(layoutParams);
                        return true;
                    }
                });
                popupMenu.show();
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        int i10 = h7.n;
        h7 h7Var = (h7) ViewDataBinding.inflateInternal(from, R.layout.row_seasons, viewGroup, false, DataBindingUtil.getDefaultComponent());
        h7Var.a(this.K);
        return new b(h7Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.D.d();
        this.f69310t = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(@NonNull b bVar) {
        super.onViewDetachedFromWindow(bVar);
        this.f69310t = false;
    }

    public class b extends RecyclerView.ViewHolder {

        /* renamed from: b, reason: collision with root package name */
        public final h7 f69318b;

        public class a implements LevelPlayInterstitialAdListener {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LevelPlayInterstitialAd f69320a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f69321b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ h5.a f69322c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f69323d;

            public a(LevelPlayInterstitialAd levelPlayInterstitialAd, boolean z2, h5.a aVar, int i2) {
                this.f69320a = levelPlayInterstitialAd;
                this.f69321b = z2;
                this.f69322c = aVar;
                this.f69323d = i2;
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public final /* synthetic */ void onAdClicked(LevelPlayAdInfo levelPlayAdInfo) {
                mh.a.a(this, levelPlayAdInfo);
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public final void onAdClosed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                b bVar = b.this;
                if (k.this.A.b().f1() == null || !android.support.v4.media.session.i.s(k.this.A, "adblocker")) {
                    return;
                }
                boolean z2 = this.f69321b;
                h5.a aVar = this.f69322c;
                if (!z2) {
                    k.c(k.this, aVar);
                } else {
                    x5.b.c(k.this.B);
                    bVar.k(aVar, this.f69323d);
                }
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public final void onAdDisplayFailed(@NonNull LevelPlayAdError levelPlayAdError, @NonNull LevelPlayAdInfo levelPlayAdInfo) {
                Log.e("LevelPlayAds", levelPlayAdError.toString());
                b bVar = b.this;
                if (k.this.A.b().f1() == null || !android.support.v4.media.session.i.s(k.this.A, "adblocker")) {
                    return;
                }
                com.kaopiz.kprogresshud.d dVar = k.this.M;
                if (dVar != null) {
                    dVar.b();
                }
                b.b(bVar);
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public final void onAdDisplayed(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                com.kaopiz.kprogresshud.d dVar = k.this.M;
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
                b bVar = b.this;
                if (k.this.A.b().f1() == null || !android.support.v4.media.session.i.s(k.this.A, "adblocker")) {
                    return;
                }
                com.kaopiz.kprogresshud.d dVar = k.this.M;
                if (dVar != null) {
                    dVar.b();
                }
                b.b(bVar);
            }

            @Override // com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener
            public final void onAdLoaded(@NonNull LevelPlayAdInfo levelPlayAdInfo) {
                this.f69320a.showAd((SerieDetailsActivity) k.this.B);
            }
        }

        public b(@NonNull h7 h7Var) {
            super(h7Var.getRoot());
            this.f69318b = h7Var;
        }

        public static void b(b bVar) {
            k kVar = k.this;
            Context context = kVar.B;
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return;
            }
            t8.d.c(kVar.B, "If you are using any Ad-blockers like Adguard DNS or DNS ad-blockers etc, Please Disable Ad-blocker and Restart app then Try again.");
        }

        public final void c(h5.a aVar, int i2) {
            k kVar = k.this;
            int i10 = kVar.f69313w;
            h7.c cVar = kVar.f69316z;
            if (i10 == 1 && a6.l0.f(cVar) == 1) {
                kVar.G.b();
                k(aVar, i2);
                return;
            }
            Context context = kVar.B;
            if (z5.a.a(context)) {
                k(aVar, i2);
                return;
            }
            int b10 = aVar.b();
            int i11 = kVar.f69313w;
            if (b10 == 1) {
                if (i11 == 1 && a6.l0.f(cVar) == 1) {
                    k(aVar, i2);
                    return;
                } else if (a6.l0.f(cVar) == 1 && i11 == 0) {
                    k(aVar, i2);
                    return;
                } else {
                    h(aVar, i2, true);
                    return;
                }
            }
            h7.e eVar = kVar.A;
            if (eVar.b().x0() == 1) {
                Dialog f = a3.f(context, 1, R.layout.episode_webview, false);
                WindowManager.LayoutParams g2 = a6.j0.g(f.getWindow(), 0);
                a6.k0.o(f, g2);
                g2.gravity = 80;
                g2.width = -1;
                g2.height = -1;
                kVar.k = new b0(i2, f, aVar, this).start();
                f.show();
                f.getWindow().setAttributes(g2);
                return;
            }
            if (eVar.b().h2() != 1 || i11 == 1 || a6.l0.f(cVar) != 0) {
                if (eVar.b().h2() == 0 && i11 == 0) {
                    k(aVar, i2);
                    return;
                } else if (a6.l0.f(cVar) == 1 && i11 == 0) {
                    k(aVar, i2);
                    return;
                } else {
                    t8.d.h(context);
                    return;
                }
            }
            if (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "clickcounter")) {
                h(aVar, i2, true);
                return;
            }
            x5.b.b(context);
            if (x5.b.f80615a == eVar.b().K()) {
                h(aVar, i2, true);
            } else {
                x5.b.a(context);
                k(aVar, i2);
            }
        }

        public final void d(h5.a aVar, CastSession castSession, String str) {
            String k = aVar.k();
            String o3 = aVar.o();
            StringBuilder sb2 = new StringBuilder();
            k kVar = k.this;
            sb2.append(kVar.f69312v);
            sb2.append(" : S0");
            sb2.append(kVar.f69306p);
            sb2.append(ExifInterface.LONGITUDE_EAST);
            sb2.append(aVar.e());
            sb2.append(" : ");
            sb2.append(aVar.k());
            String sb3 = sb2.toString();
            MediaMetadata mediaMetadata = new MediaMetadata(1);
            mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", sb3);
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
            Context context = kVar.B;
            s7.a b10 = s7.a.b(context);
            PopupMenu popupMenu = new PopupMenu(context, this.f69318b.f74983b);
            popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
            popupMenu.setOnMenuItemClickListener(new c7.q1(this, a10, 3, j10));
            popupMenu.show();
        }

        public final void e(h5.a aVar, int i2, boolean z2) {
            k kVar = k.this;
            String f12 = kVar.A.b().f1();
            h7.e eVar = kVar.A;
            if (f12 != null && android.support.v4.media.session.i.s(eVar, "adblocker")) {
                kVar.M.e();
            }
            LevelPlayRewardedAd levelPlayRewardedAd = new LevelPlayRewardedAd(eVar.b().X0());
            levelPlayRewardedAd.setListener(new t(this, levelPlayRewardedAd, z2, aVar, i2));
            levelPlayRewardedAd.loadAd();
            String f13 = eVar.b().f1();
            Context context = kVar.B;
            if (f13 == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                Toast.makeText(context, "Loading ad, please wait...", 1).show();
            } else if (!z2) {
                k.c(kVar, aVar);
            } else {
                x5.b.c(context);
                k(aVar, i2);
            }
        }

        public final void f(h5.a aVar, int i2, boolean z2) {
            k kVar = k.this;
            String f12 = kVar.A.b().f1();
            h7.e eVar = kVar.A;
            if (f12 != null && android.support.v4.media.session.i.s(eVar, "adblocker")) {
                kVar.M.e();
            }
            LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(eVar.b().V0());
            levelPlayInterstitialAd.setListener(new a(levelPlayInterstitialAd, z2, aVar, i2));
            levelPlayInterstitialAd.loadAd();
            String f13 = eVar.b().f1();
            Context context = kVar.B;
            if (f13 == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                Toast.makeText(context, "Loading ad, please wait...", 1).show();
            } else if (!z2) {
                k.c(kVar, aVar);
            } else {
                x5.b.c(context);
                k(aVar, i2);
            }
        }

        public final void g(int i2, h5.a aVar, h5.b bVar, String str) {
            k kVar = k.this;
            int X1 = kVar.A.b().X1();
            h7.e eVar = kVar.A;
            if (X1 != 1 && bVar != null && bVar.y() != null && !bVar.y().isEmpty()) {
                eVar.b().Z3(bVar.y());
            }
            if (eVar.b().X1() != 1 && bVar != null && bVar.G() != null && !bVar.G().isEmpty()) {
                eVar.b().k5(bVar.G());
            }
            int z2 = eVar.b().X1() == 1 ? 1 : bVar != null ? bVar.z() : 0;
            String s10 = eVar.b().X1() == 1 ? null : bVar.s();
            String r3 = eVar.b().X1() == 1 ? null : bVar.r();
            int q2 = eVar.b().X1() != 1 ? bVar.q() : 0;
            Integer j10 = a6.i0.j(aVar);
            String k = aVar.k();
            String valueOf = String.valueOf(aVar.i());
            String valueOf2 = String.valueOf(aVar.i());
            String o3 = aVar.o();
            String str2 = "S0" + kVar.f69306p + ExifInterface.LONGITUDE_EAST + aVar.e() + " : " + aVar.k();
            Context context = kVar.B;
            Intent intent = new Intent(context, (Class<?>) EasyPlexMainPlayer.class);
            Integer valueOf3 = Integer.valueOf(i2);
            Integer valueOf4 = Integer.valueOf(kVar.f69313w);
            int intValue = aVar.g().intValue();
            int intValue2 = aVar.n().intValue();
            float parseFloat = Float.parseFloat(aVar.r());
            String str3 = kVar.f69305o;
            String str4 = kVar.f69306p;
            String str5 = kVar.f69309s;
            intent.putExtra("easyplex_media_key", k5.a.c(str3, null, null, "1", str2, str, o3, null, j10, str4, valueOf2, str5, k, kVar.f69311u, valueOf3, valueOf, valueOf4, z2, kVar.n, kVar.f69314x, intValue, intValue2, kVar.I, kVar.f69312v, parseFloat, s10, r3, q2));
            intent.putExtra("movie", kVar.f69308r);
            context.startActivity(intent);
            t8.i.a(aVar, kVar.f69308r, kVar.f69316z, kVar.E, kVar.I, kVar.f69306p, str5, kVar.f69311u, "1", kVar.F, kVar.A);
        }

        public final void h(final h5.a aVar, final int i2, final boolean z2) {
            k kVar = k.this;
            String a02 = kVar.A.b().a0();
            Context context = kVar.B;
            if (context.getString(R.string.wortise).equals(a02)) {
                kVar.f69301i.showAd();
                kVar.f69301i.setListener(new j0(this, z2, aVar, i2));
                return;
            }
            boolean equals = context.getString(R.string.applovin).equals(a02);
            h7.e eVar = kVar.A;
            if (equals) {
                MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(eVar.b().F(), (SerieDetailsActivity) context);
                kVar.f69302j = maxRewardedAd;
                maxRewardedAd.loadAd();
                if (kVar.f69302j.isReady()) {
                    kVar.f69302j.showAd();
                }
                kVar.f69302j.setListener(new k0(this, z2, aVar, i2));
                return;
            }
            if (context.getString(R.string.vungle).equals(a02)) {
                Vungle.playAd(eVar.b().f2(), new AdConfig(), new l0(this, z2, aVar, i2));
                return;
            }
            if (context.getString(R.string.ironsource).equals(a02)) {
                if (a6.i0.s(eVar, "1")) {
                    if (z2) {
                        f(aVar, i2, z2);
                        return;
                    } else {
                        e(aVar, i2, z2);
                        return;
                    }
                }
                if (a6.i0.s(eVar, "2")) {
                    f(aVar, i2, z2);
                    return;
                } else {
                    e(aVar, i2, z2);
                    return;
                }
            }
            if (context.getString(R.string.unityads).equals(a02)) {
                if (a6.i0.s(eVar, "1")) {
                    if (z2) {
                        j(aVar, i2, z2);
                        return;
                    } else {
                        i(aVar, i2, z2);
                        return;
                    }
                }
                if (a6.i0.s(eVar, "2")) {
                    j(aVar, i2, z2);
                    return;
                } else {
                    i(aVar, i2, z2);
                    return;
                }
            }
            if (context.getString(R.string.admob).equals(a02)) {
                RewardedAd rewardedAd = kVar.C;
                if (rewardedAd == null) {
                    Toast.makeText(context, "The rewarded ad wasn't ready yet", 0).show();
                    return;
                } else {
                    rewardedAd.setFullScreenContentCallback(new w(this));
                    kVar.C.show((SerieDetailsActivity) context, new OnUserEarnedRewardListener() { // from class: l8.n
                        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
                        public final void onUserEarnedReward(RewardItem rewardItem) {
                            k.b bVar = k.b.this;
                            boolean z3 = z2;
                            h5.a aVar2 = aVar;
                            if (z3) {
                                bVar.k(aVar2, i2);
                            } else {
                                k.c(k.this, aVar2);
                            }
                        }
                    });
                    return;
                }
            }
            if (!context.getString(R.string.appodeal).equals(a02)) {
                if (context.getString(R.string.facebook).equals(a02)) {
                    InterstitialAd interstitialAd = new InterstitialAd(context, eVar.b().l());
                    interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new v(this, interstitialAd, z2, aVar, i2)).build());
                    return;
                } else {
                    if (context.getString(R.string.wortise).equals(a02)) {
                        kVar.f69301i.showAd();
                        kVar.f69301i.setListener(new j0(this, z2, aVar, i2));
                        return;
                    }
                    return;
                }
            }
            Appodeal.show((SerieDetailsActivity) context, 128);
            Appodeal.setRewardedVideoCallbacks(new u(this, z2, aVar, i2));
            if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                Toast.makeText(context, "Loading ad, please wait...", 1).show();
            } else if (!z2) {
                k.c(kVar, aVar);
            } else {
                x5.b.c(context);
                k(aVar, i2);
            }
        }

        public final void i(h5.a aVar, int i2, boolean z2) {
            k kVar = k.this;
            String f12 = kVar.A.b().f1();
            h7.e eVar = kVar.A;
            if (f12 != null && android.support.v4.media.session.i.s(eVar, "adblocker")) {
                kVar.M.e();
            }
            UnityAds.load(eVar.b().Q1(), new x(this, z2, aVar, i2));
            String f13 = eVar.b().f1();
            Context context = kVar.B;
            if (f13 == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                Toast.makeText(context, "Loading ad, please wait...", 1).show();
            } else if (!z2) {
                k.c(kVar, aVar);
            } else {
                x5.b.c(context);
                k(aVar, i2);
            }
        }

        public final void j(h5.a aVar, int i2, boolean z2) {
            k kVar = k.this;
            String f12 = kVar.A.b().f1();
            h7.e eVar = kVar.A;
            if (f12 != null && android.support.v4.media.session.i.s(eVar, "adblocker")) {
                kVar.M.e();
            }
            UnityAds.load(eVar.b().P1(), new C1782b(z2, aVar, i2));
            String f13 = eVar.b().f1();
            Context context = kVar.B;
            if (f13 == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                Toast.makeText(context, "Loading ad, please wait...", 1).show();
            } else if (!z2) {
                k.c(kVar, aVar);
            } else {
                x5.b.c(context);
                k(aVar, i2);
            }
        }

        @SuppressLint({"StaticFieldLeak"})
        public final void k(h5.a aVar, int i2) {
            String checkSecureEnvi;
            k kVar = k.this;
            if (kVar.A.b().X1() == 1) {
                String l4 = a6.w0.l("https://vidsrc.xyz/embed/", "tv?imdb=" + kVar.f69308r.K() + "&season=" + kVar.f69306p + "&episode=" + aVar.e());
                vt.a.f80298a.e(l4, new Object[0]);
                Intent intent = new Intent(kVar.B, (Class<?>) EmbedActivity.class);
                intent.putExtra("link", l4);
                kVar.B.startActivity(intent);
                return;
            }
            if (aVar.q().isEmpty()) {
                t8.d.f(kVar.B);
                return;
            }
            CastSession c2 = CastContext.e().d().c();
            if (kVar.A.b().A1() == 1) {
                String[] strArr = new String[aVar.q().size()];
                for (int i10 = 0; i10 < aVar.q().size(); i10++) {
                    if (kVar.A.b().A0() == 1) {
                        strArr[i10] = aVar.q().get(i10).D() + " - " + aVar.q().get(i10).A();
                    } else {
                        strArr[i10] = aVar.q().get(i10).D();
                    }
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(kVar.B, R.style.MyAlertDialogTheme);
                builder.setTitle(R.string.source_quality);
                builder.setCancelable(true);
                builder.setItems(strArr, new m(this, aVar, c2, i2, 0));
                builder.show();
                return;
            }
            if (aVar.q().get(0).y() != null && !aVar.q().get(0).y().isEmpty()) {
                t8.c.f78949o = aVar.q().get(0).y();
            }
            if (aVar.q().get(0).G() != null && !aVar.q().get(0).G().isEmpty()) {
                t8.c.f78950p = aVar.q().get(0).G();
            }
            if (aVar.q().get(0).u() == 1) {
                Intent intent2 = new Intent(kVar.B, (Class<?>) EmbedActivity.class);
                intent2.putExtra("link", aVar.q().get(0).C());
                kVar.B.startActivity(intent2);
                return;
            }
            if (aVar.q().get(0).F() == 1) {
                kVar.H = new i1.b(kVar.B);
                if (kVar.A.b().N0() != null && !m4.b.b(kVar.A)) {
                    i1.b.e = a6.n0.h(kVar.A, kVar.H);
                }
                i1.b bVar = kVar.H;
                String str = t8.c.k;
                bVar.getClass();
                i1.b.f66269d = str;
                i1.b bVar2 = kVar.H;
                bVar2.f66272b = new f0(this, aVar, i2);
                bVar2.b(aVar.q().get(0).C());
                return;
            }
            if (c2 != null && c2.c()) {
                String C = aVar.q().get(0).C();
                if (!C.startsWith(ProxyConfig.MATCH_HTTP)) {
                    String concat = DtbConstants.HTTPS.concat(C);
                    C = (kVar.A.b().f1() == null || !android.support.v4.media.session.i.s(kVar.A, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                }
                d(aVar, c2, C);
                return;
            }
            if (kVar.A.b().Y1() != 1) {
                String C2 = aVar.q().get(0).C();
                if (!C2.startsWith(ProxyConfig.MATCH_HTTP)) {
                    String concat2 = DtbConstants.HTTPS.concat(C2);
                    C2 = (kVar.A.b().f1() == null || !android.support.v4.media.session.i.s(kVar.A, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                }
                if (kVar.A.b().f1() != null && android.support.v4.media.session.i.s(kVar.A, "linkcheck")) {
                    a7.i.p(C2);
                }
                g(i2, aVar, aVar.q().get(0), C2);
                return;
            }
            Dialog dialog = new Dialog(kVar.B);
            WindowManager.LayoutParams g2 = a6.j0.g(b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
            a6.k0.o(dialog, g2);
            g2.gravity = 80;
            g2.width = -1;
            g2.height = -1;
            LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
            LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
            LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
            LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
            String C3 = aVar.q().get(0).C();
            if (C3.startsWith(ProxyConfig.MATCH_HTTP)) {
                checkSecureEnvi = C3;
            } else {
                String concat3 = DtbConstants.HTTPS.concat(C3);
                checkSecureEnvi = (kVar.A.b().f1() == null || !android.support.v4.media.session.i.s(kVar.A, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : x5.d.a(concat3);
            }
            if (kVar.A.b().f1() != null && android.support.v4.media.session.i.s(kVar.A, "linkcheck")) {
                a7.i.p(checkSecureEnvi);
            }
            String str2 = checkSecureEnvi;
            linearLayout.setOnClickListener(new a6.x((Object) this, str2, (Object) aVar, dialog, 2));
            int i11 = 3;
            linearLayout2.setOnClickListener(new z2((Object) this, str2, (Object) aVar, dialog, i11));
            linearLayout4.setOnClickListener(new c7.j2(this, str2, aVar, dialog, i11));
            linearLayout3.setOnClickListener(new a6.f1(i2, 4, dialog, this, aVar, checkSecureEnvi));
            dialog.show();
            dialog.getWindow().setAttributes(g2);
            dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.b0(dialog, 7));
            dialog.show();
            dialog.getWindow().setAttributes(g2);
        }

        /* renamed from: l8.k$b$b, reason: collision with other inner class name */
        public class C1782b implements IUnityAdsLoadListener {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f69324b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ h5.a f69325c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f69326d;

            public C1782b(boolean z2, h5.a aVar, int i2) {
                this.f69324b = z2;
                this.f69325c = aVar;
                this.f69326d = i2;
            }

            @Override // com.unity3d.ads.IUnityAdsLoadListener
            public final void onUnityAdsAdLoaded(String str) {
                k kVar = k.this;
                UnityAds.show((SerieDetailsActivity) kVar.B, kVar.A.b().P1(), new a());
            }

            @Override // com.unity3d.ads.IUnityAdsLoadListener
            public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
                a6.j0.p("Ad load failed: ", str2, "ExoPlayerLib");
                b bVar = b.this;
                if (k.this.A.b().f1() == null || !android.support.v4.media.session.i.s(k.this.A, "adblocker")) {
                    return;
                }
                com.kaopiz.kprogresshud.d dVar = k.this.M;
                if (dVar != null) {
                    dVar.b();
                }
                b.b(bVar);
            }

            /* renamed from: l8.k$b$b$a */
            public class a implements IUnityAdsShowListener {
                public a() {
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
                    C1782b c1782b = C1782b.this;
                    if (k.this.A.b().f1() == null || !android.support.v4.media.session.i.s(k.this.A, "adblocker")) {
                        return;
                    }
                    if (!c1782b.f69324b) {
                        k.c(k.this, c1782b.f69325c);
                    } else {
                        x5.b.c(k.this.B);
                        b.this.k(c1782b.f69325c, c1782b.f69326d);
                    }
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
                    a6.j0.p("Ad show failed: ", str2, "ExoPlayerLib");
                    C1782b c1782b = C1782b.this;
                    if (k.this.A.b().f1() == null || !android.support.v4.media.session.i.s(k.this.A, "adblocker")) {
                        return;
                    }
                    com.kaopiz.kprogresshud.d dVar = k.this.M;
                    if (dVar != null) {
                        dVar.b();
                    }
                    b.b(b.this);
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowStart(String str) {
                    com.kaopiz.kprogresshud.d dVar = k.this.M;
                    if (dVar != null) {
                        dVar.b();
                    }
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowClick(String str) {
                }
            }
        }
    }
}
