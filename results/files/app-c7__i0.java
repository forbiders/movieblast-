package c7;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.PopupMenu;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.paging.PagedListAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.ProxyConfig;
import c7.i0;
import com.amazon.device.ads.DtbConstants;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.appodeal.ads.Appodeal;
import com.facebook.ads.InterstitialAd;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.common.images.WebImage;
import com.ironsource.L6;
import com.movieblast.R;
import com.movieblast.data.local.entity.History;
import com.movieblast.data.model.episode.LatestEpisodes;
import com.movieblast.ui.base.BaseActivity;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import com.vungle.ads.BuildConfig;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Vungle;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class i0 extends PagedListAdapter<LatestEpisodes, b> {

    /* renamed from: y, reason: collision with root package name */
    public static final a f6751y = new a();

    /* renamed from: i, reason: collision with root package name */
    public final sm.a f6752i;

    /* renamed from: j, reason: collision with root package name */
    public final Context f6753j;
    public History k;

    /* renamed from: l, reason: collision with root package name */
    public final r5.m f6754l;

    /* renamed from: m, reason: collision with root package name */
    public final r5.a f6755m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final h7.e f6756o;

    /* renamed from: p, reason: collision with root package name */
    public final h7.c f6757p;

    /* renamed from: q, reason: collision with root package name */
    public final h7.g f6758q;

    /* renamed from: r, reason: collision with root package name */
    public String f6759r;

    /* renamed from: s, reason: collision with root package name */
    public CountDownTimer f6760s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6761t;

    /* renamed from: u, reason: collision with root package name */
    public RewardedAd f6762u;

    /* renamed from: v, reason: collision with root package name */
    public final t8.b f6763v;

    /* renamed from: w, reason: collision with root package name */
    public com.wortise.res.rewarded.RewardedAd f6764w;

    /* renamed from: x, reason: collision with root package name */
    public MaxRewardedAd f6765x;

    public class a extends DiffUtil.ItemCallback<LatestEpisodes> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        @SuppressLint({"DiffUtilEquals"})
        public final boolean areContentsTheSame(LatestEpisodes latestEpisodes, @NotNull LatestEpisodes latestEpisodes2) {
            return latestEpisodes.equals(latestEpisodes2);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(LatestEpisodes latestEpisodes, LatestEpisodes latestEpisodes2) {
            return latestEpisodes.H().equals(latestEpisodes2.H());
        }
    }

    public class b extends RecyclerView.ViewHolder {

        /* renamed from: b, reason: collision with root package name */
        public final s5.s2 f6766b;

        public b(@NonNull s5.s2 s2Var) {
            super(s2Var.getRoot());
            this.f6766b = s2Var;
        }

        public static void b(b bVar, LatestEpisodes latestEpisodes, String str) {
            bVar.getClass();
            String D = latestEpisodes.D();
            i0 i0Var = i0.this;
            i0Var.f6759r = D;
            String I = latestEpisodes.I();
            int intValue = latestEpisodes.r().intValue();
            String valueOf = String.valueOf(latestEpisodes.B());
            String valueOf2 = String.valueOf(latestEpisodes.q());
            String A = latestEpisodes.A();
            String S = latestEpisodes.S();
            String Q = latestEpisodes.Q();
            String str2 = "S0" + latestEpisodes.N() + ExifInterface.LONGITUDE_EAST + latestEpisodes.B() + " : " + latestEpisodes.A();
            float W = latestEpisodes.W();
            Context context = i0Var.f6753j;
            Intent intent = new Intent(context, (Class<?>) EasyPlexMainPlayer.class);
            intent.putExtra("easyplex_media_key", k5.a.c(String.valueOf(latestEpisodes.H()), null, Q, "anime", str2, str, S, null, Integer.valueOf(Integer.parseInt(valueOf)), String.valueOf(latestEpisodes.N()), valueOf2, String.valueOf(intValue), A, latestEpisodes.P(), 0, String.valueOf(latestEpisodes.q()), latestEpisodes.L(), latestEpisodes.G().intValue(), I, latestEpisodes.K(), latestEpisodes.E().intValue(), latestEpisodes.R().intValue(), i0Var.f6759r, latestEpisodes.getName(), W, latestEpisodes.w(), latestEpisodes.u(), latestEpisodes.s()));
            context.startActivity(intent);
            i0Var.k = new History(String.valueOf(latestEpisodes.H()), String.valueOf(latestEpisodes.H()), latestEpisodes.S(), str2, "", "");
            h7.c cVar = i0Var.f6757p;
            if (cVar.b().b() != null) {
                i0Var.k.f57410j0 = String.valueOf(cVar.b().b());
            }
            i0Var.k.K1(W);
            i0Var.k.f57415o0 = latestEpisodes.getName();
            i0Var.k.o1(latestEpisodes.K());
            i0Var.k.A1(str2);
            i0Var.k.F0(latestEpisodes.S());
            i0Var.k.A0 = String.valueOf(latestEpisodes.B());
            i0Var.k.f57426z0 = String.valueOf(intValue);
            History history = i0Var.k;
            history.f57424x0 = intValue;
            history.f57420t0 = "anime";
            history.B1(String.valueOf(latestEpisodes.H()));
            History history2 = i0Var.k;
            history2.B0 = 0;
            history2.E0 = valueOf2;
            history2.C0 = latestEpisodes.A();
            History history3 = i0Var.k;
            history3.G0 = valueOf2;
            history3.F0 = String.valueOf(latestEpisodes.H());
            i0Var.k.D0 = String.valueOf(latestEpisodes.N());
            i0Var.k.f57426z0 = String.valueOf(intValue);
            i0Var.k.f57423w0 = latestEpisodes.P();
            i0Var.k.d1(I);
            i0Var.k.p1(latestEpisodes.L().intValue());
            i0Var.k.f57425y0 = i0Var.f6759r;
            i0Var.f6752i.b(new ym.a(new a7.g(bVar, 6)).d(jn.a.f68260b).a());
        }

        public static void c(int i2, b bVar, LatestEpisodes latestEpisodes, String str) {
            bVar.getClass();
            String I = latestEpisodes.I();
            int intValue = latestEpisodes.M().intValue();
            String valueOf = String.valueOf(latestEpisodes.B());
            String valueOf2 = String.valueOf(latestEpisodes.z());
            String A = latestEpisodes.A();
            String S = latestEpisodes.S();
            String Q = latestEpisodes.Q();
            String str2 = "S0" + latestEpisodes.N() + ExifInterface.LONGITUDE_EAST + latestEpisodes.B() + " : " + latestEpisodes.A();
            float W = latestEpisodes.W();
            i0 i0Var = i0.this;
            Intent intent = new Intent(i0Var.f6753j, (Class<?>) EasyPlexMainPlayer.class);
            intent.putExtra("easyplex_media_key", k5.a.c(String.valueOf(latestEpisodes.H()), null, Q, "1", str2, str, S, null, Integer.valueOf(Integer.parseInt(valueOf)), String.valueOf(latestEpisodes.N()), String.valueOf(latestEpisodes.z()), String.valueOf(latestEpisodes.M()), A, latestEpisodes.P(), 0, String.valueOf(latestEpisodes.z()), latestEpisodes.L(), latestEpisodes.G().intValue(), I, latestEpisodes.K(), latestEpisodes.E().intValue(), latestEpisodes.R().intValue(), i0Var.f6759r, latestEpisodes.getName(), W, latestEpisodes.w(), latestEpisodes.u(), latestEpisodes.s()));
            i0Var.f6753j.startActivity(intent);
            i0Var.k = new History(String.valueOf(latestEpisodes.H()), String.valueOf(latestEpisodes.H()), latestEpisodes.K(), str2, "", "");
            h7.c cVar = i0Var.f6757p;
            if (cVar.b().b() != null) {
                i0Var.k.f57410j0 = String.valueOf(cVar.b().b());
            }
            i0Var.k.f57415o0 = latestEpisodes.getName();
            i0Var.k.o1(latestEpisodes.K());
            i0Var.k.A1(str2);
            i0Var.k.F0(latestEpisodes.S());
            i0Var.k.A0 = String.valueOf(latestEpisodes.B());
            i0Var.k.f57426z0 = String.valueOf(intValue);
            History history = i0Var.k;
            history.f57424x0 = intValue;
            history.B0 = i2;
            history.f57420t0 = "1";
            history.B1(String.valueOf(latestEpisodes.H()));
            History history2 = i0Var.k;
            history2.E0 = valueOf2;
            history2.C0 = latestEpisodes.A();
            History history3 = i0Var.k;
            history3.G0 = valueOf2;
            history3.F0 = String.valueOf(latestEpisodes.H());
            i0Var.k.D0 = String.valueOf(latestEpisodes.N());
            i0Var.k.f57426z0 = String.valueOf(latestEpisodes.M());
            i0Var.k.f57423w0 = latestEpisodes.P();
            i0Var.k.d1(I);
            i0Var.k.p1(latestEpisodes.L().intValue());
            i0Var.k.K1(latestEpisodes.W());
            i0Var.k.f57425y0 = i0Var.f6759r;
            i0Var.f6752i.b(new ym.a(new androidx.core.view.t(bVar, 2)).d(jn.a.f68260b).a());
        }

        public static void d(b bVar) {
            i0 i0Var = i0.this;
            Context context = i0Var.f6753j;
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return;
            }
            t8.d.c(i0Var.f6753j, "If you are using any Ad-blockers like Adguard DNS or DNS ad-blockers etc, Please Disable Ad-blocker and Restart app then Try again.");
        }

        public static void e(b bVar, LatestEpisodes latestEpisodes) {
            bVar.getClass();
            i0 i0Var = i0.this;
            i1.b bVar2 = new i1.b(i0Var.f6753j);
            h7.e eVar = i0Var.f6756o;
            if (eVar.b().N0() != null && !m4.b.b(eVar)) {
                i1.b.e = eVar.b().N0();
            }
            i1.b.f66269d = t8.c.k;
            bVar2.f66272b = new a1(bVar, latestEpisodes);
            bVar2.b(latestEpisodes.J());
        }

        public final void f() {
            i0 i0Var = i0.this;
            if (i0Var.f6762u == null) {
                i0Var.getClass();
                RewardedAd.load(i0Var.f6753j, i0Var.f6756o.b().r(), new AdRequest.Builder().build(), new s0(this));
            }
        }

        public final void g(LatestEpisodes latestEpisodes, int i2) {
            i0 i0Var = i0.this;
            int X1 = i0Var.f6756o.b().X1();
            Context context = i0Var.f6753j;
            if (X1 == 1) {
                String l4 = a6.w0.l("https://vidsrc.xyz/embed/", "tv?imdb=" + latestEpisodes.I() + "&season=" + latestEpisodes.N() + "&episode=" + latestEpisodes.B());
                vt.a.f80298a.e(l4, new Object[0]);
                Intent intent = new Intent(context, (Class<?>) EmbedActivity.class);
                intent.putExtra("link", l4);
                context.startActivity(intent);
                return;
            }
            i0Var.f6759r = latestEpisodes.D();
            if (latestEpisodes.x().equals("1")) {
                String J = latestEpisodes.J();
                Intent intent2 = new Intent(context, (Class<?>) EmbedActivity.class);
                intent2.putExtra("link", J);
                context.startActivity(intent2);
                return;
            }
            if (latestEpisodes.T() == 1) {
                i1.b bVar = new i1.b(context);
                bVar.f66272b = new m0(this, latestEpisodes);
                bVar.b(latestEpisodes.J());
                return;
            }
            CastSession i10 = a7.h.i(context);
            h7.e eVar = i0Var.f6756o;
            if (i10 == null || !i10.c()) {
                a6.m0.f(i0Var.f6754l.f74036j.M(String.valueOf(latestEpisodes.z()), eVar.b().f70498a).f(jn.a.f68260b)).b(new r0(this, latestEpisodes, i2));
                return;
            }
            String J2 = latestEpisodes.J();
            if (!J2.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat = DtbConstants.HTTPS.concat(J2);
                J2 = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
            }
            CastSession i11 = a7.h.i(context);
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
            RemoteMediaClient j10 = i11.j();
            if (j10 == null) {
                vt.a.a("TAG").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
                return;
            }
            s7.a b10 = s7.a.b(context);
            PopupMenu popupMenu = new PopupMenu(context, this.f6766b.f75443b);
            popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
            popupMenu.setOnMenuItemClickListener(new a6.e0(this, a10, j10));
            popupMenu.show();
        }

        public final void h(LatestEpisodes latestEpisodes) {
            i0 i0Var = i0.this;
            if (i0Var.f6756o.b().w1() == 1) {
                return;
            }
            h7.e eVar = i0Var.f6756o;
            int M0 = eVar.b().M0();
            Context context = i0Var.f6753j;
            if (M0 == 1 && i0Var.f6758q.b().a() == null) {
                Toast.makeText(context, R.string.you_must_be_logged_in_to_download_the_stream, 0).show();
                return;
            }
            if (latestEpisodes.y() != 1) {
                Toast.makeText(context, R.string.stream_is_currently_not_available_for_this_media, 0).show();
                return;
            }
            if (eVar.b().X1() != 1) {
                String J = latestEpisodes.J();
                i0Var.f6759r = latestEpisodes.D();
                a6.m0.f(i0Var.f6754l.f74036j.L(String.valueOf(latestEpisodes.q()), eVar.b().f70498a).f(jn.a.f68260b)).b(new x0(this, latestEpisodes, J));
                return;
            }
            String l4 = a6.w0.l("https://vidsrc.xyz/embed/", "tv?imdb=" + latestEpisodes.I() + "&season=" + latestEpisodes.N() + "&episode=" + latestEpisodes.B());
            vt.a.f80298a.e(l4, new Object[0]);
            Intent intent = new Intent(context, (Class<?>) EmbedActivity.class);
            intent.putExtra("link", l4);
            context.startActivity(intent);
        }

        public final void i(final int i2, final LatestEpisodes latestEpisodes, final String str) {
            i0 i0Var = i0.this;
            String X = i0Var.f6756o.b().X();
            Context context = i0Var.f6753j;
            boolean equals = context.getString(R.string.applovin).equals(X);
            h7.e eVar = i0Var.f6756o;
            if (equals) {
                MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(eVar.b().F(), (BaseActivity) context);
                i0Var.f6765x = maxRewardedAd;
                maxRewardedAd.loadAd();
                if (i0Var.f6765x.isReady()) {
                    i0Var.f6765x.showAd();
                }
                i0Var.f6765x.setListener(new c1(i2, this, latestEpisodes, str));
                return;
            }
            if (context.getString(R.string.wortise).equals(X)) {
                com.wortise.res.rewarded.RewardedAd rewardedAd = new com.wortise.res.rewarded.RewardedAd(context, eVar.b().q2());
                i0Var.f6764w = rewardedAd;
                rewardedAd.loadAd();
                i0Var.f6764w.showAd();
                i0Var.f6764w.setListener(new t0(i2, this, latestEpisodes, str));
                return;
            }
            if (BuildConfig.OMSDK_PARTNER_NAME.equals(X)) {
                Vungle.loadAd(eVar.b().f2(), new e1());
                Vungle.playAd(eVar.b().f2(), new AdConfig(), new f1(i2, this, latestEpisodes, str));
                return;
            }
            if ("Ironsource".equals(X)) {
                LevelPlayRewardedAd levelPlayRewardedAd = new LevelPlayRewardedAd(eVar.b().X0());
                levelPlayRewardedAd.setListener(new d1(this, levelPlayRewardedAd, str, latestEpisodes, i2));
                levelPlayRewardedAd.loadAd();
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    return;
                }
                x5.b.c(context);
                if (str.equals("serie")) {
                    g(latestEpisodes, i2);
                    return;
                } else {
                    h(latestEpisodes);
                    return;
                }
            }
            if (L6.H1.equals(X)) {
                UnityAds.load(eVar.b().Q1(), new p0(i2, this, latestEpisodes, str));
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    return;
                }
                x5.b.c(context);
                if (str.equals("serie")) {
                    g(latestEpisodes, i2);
                    return;
                } else {
                    h(latestEpisodes);
                    return;
                }
            }
            if ("Admob".equals(X)) {
                RewardedAd rewardedAd2 = i0Var.f6762u;
                if (rewardedAd2 == null) {
                    Toast.makeText(context, "The rewarded ad wasn't ready yet", 0).show();
                    return;
                } else {
                    rewardedAd2.setFullScreenContentCallback(new q0(this));
                    i0Var.f6762u.show((BaseActivity) context, new OnUserEarnedRewardListener() { // from class: c7.k0
                        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
                        public final void onUserEarnedReward(RewardItem rewardItem) {
                            i0.b bVar = this;
                            bVar.getClass();
                            boolean equals2 = str.equals("serie");
                            LatestEpisodes latestEpisodes2 = latestEpisodes;
                            if (equals2) {
                                bVar.g(latestEpisodes2, i2);
                            } else {
                                bVar.h(latestEpisodes2);
                            }
                        }
                    });
                    return;
                }
            }
            if ("Facebook".equals(X)) {
                InterstitialAd interstitialAd = new InterstitialAd(context, eVar.b().l());
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new o0(this, interstitialAd, str, latestEpisodes, i2)).build());
            } else if ("Appodeal".equals(X)) {
                Appodeal.show((BaseActivity) context, 128);
                Appodeal.setRewardedVideoCallbacks(new n0(i2, this, latestEpisodes, str));
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                } else if (!str.equals("serie")) {
                    h(latestEpisodes);
                } else {
                    x5.b.c(context);
                    g(latestEpisodes, i2);
                }
            }
        }
    }

    public i0(FragmentActivity fragmentActivity, r5.m mVar, h7.e eVar, h7.c cVar, h7.g gVar, r5.a aVar, t8.b bVar) {
        super(f6751y);
        this.f6752i = new sm.a();
        this.n = false;
        this.f6761t = false;
        this.f6753j = fragmentActivity;
        this.f6754l = mVar;
        this.f6757p = cVar;
        this.f6758q = gVar;
        this.f6756o = eVar;
        this.f6755m = aVar;
        this.f6763v = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"SetTextI18n"})
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i2) {
        final b bVar = (b) viewHolder;
        bVar.getClass();
        i0 i0Var = i0.this;
        final LatestEpisodes item = i0Var.getItem(i2);
        if (!i0Var.n) {
            h7.e eVar = i0Var.f6756o;
            if ("Appodeal".equals(eVar.b().a0())) {
                eVar.b();
            }
            i0Var.n = true;
            bVar.f();
        }
        t8.g e02 = ((t8.g) ((t8.h) com.bumptech.glide.c.f(i0Var.f6753j)).q().U(item.S())).a0().X(f0.j.f64757a).h0(m0.g.c()).e0(R.color.app_background);
        s5.s2 s2Var = bVar.f6766b;
        e02.N(s2Var.f75445d);
        s2Var.f75446g.setRating(item.W() / 2.0f);
        s2Var.f75447i.setText(String.valueOf(item.W()));
        s2Var.f75444c.setOnClickListener(new c7.a(1, bVar, item));
        s2Var.f.setText(item.getName() + " : " + ("S0" + item.N() + ExifInterface.LONGITUDE_EAST + item.B() + " : " + item.A()));
        s2Var.h.setOnClickListener(new View.OnClickListener() { // from class: c7.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i0.b bVar2 = i0.b.this;
                bVar2.getClass();
                LatestEpisodes latestEpisodes = item;
                boolean isEmpty = latestEpisodes.J().isEmpty();
                i0 i0Var2 = i0.this;
                if (isEmpty) {
                    t8.d.e(i0Var2.f6753j);
                    return;
                }
                boolean equals = latestEpisodes.U().equals("anime");
                int i10 = i2;
                if (equals) {
                    if (latestEpisodes.L().intValue() == 1 && a6.l0.f(i0Var2.f6757p) == 1) {
                        i0Var2.f6758q.b();
                        bVar2.h(latestEpisodes);
                        return;
                    }
                    if (z5.a.a(i0Var2.f6753j)) {
                        bVar2.h(latestEpisodes);
                        return;
                    }
                    h7.e eVar2 = i0Var2.f6756o;
                    int h22 = eVar2.b().h2();
                    h7.c cVar = i0Var2.f6757p;
                    Context context = i0Var2.f6753j;
                    if (h22 != 1 || latestEpisodes.L().intValue() == 1 || a6.l0.f(cVar) != 0) {
                        if (eVar2.b().h2() == 0 && latestEpisodes.L().intValue() == 0) {
                            bVar2.h(latestEpisodes);
                            return;
                        } else if (a6.l0.f(cVar) == 1 && latestEpisodes.L().intValue() == 0) {
                            bVar2.h(latestEpisodes);
                            return;
                        } else {
                            t8.d.h(context);
                            return;
                        }
                    }
                    if (eVar2.b().f1() == null || !android.support.v4.media.session.i.s(eVar2, "clickcounter")) {
                        bVar2.i(i10, latestEpisodes, "anime");
                        return;
                    }
                    x5.b.b(context);
                    if (x5.b.f80615a == eVar2.b().K()) {
                        bVar2.i(i10, latestEpisodes, "anime");
                        return;
                    } else {
                        x5.b.a(context);
                        bVar2.h(latestEpisodes);
                        return;
                    }
                }
                if (latestEpisodes.L().intValue() == 1 && a6.l0.f(i0Var2.f6757p) == 1) {
                    i0Var2.f6758q.b();
                    bVar2.g(latestEpisodes, i10);
                    return;
                }
                if (z5.a.a(i0Var2.f6753j)) {
                    bVar2.g(latestEpisodes, i10);
                    return;
                }
                h7.e eVar3 = i0Var2.f6756o;
                int x02 = eVar3.b().x0();
                Context context2 = i0Var2.f6753j;
                if (x02 == 1) {
                    Dialog f = a6.a3.f(context2, 1, R.layout.episode_webview, false);
                    WindowManager.LayoutParams g2 = a6.j0.g(f.getWindow(), 0);
                    a6.k0.o(f, g2);
                    g2.gravity = 80;
                    g2.width = -1;
                    g2.height = -1;
                    i0Var2.f6760s = new b1(bVar2, f, latestEpisodes, i10).start();
                    f.show();
                    f.getWindow().setAttributes(g2);
                    return;
                }
                int h23 = eVar3.b().h2();
                h7.c cVar2 = i0Var2.f6757p;
                if (h23 != 1 || latestEpisodes.L().intValue() == 1 || a6.l0.f(cVar2) != 0) {
                    if (eVar3.b().h2() == 0 && latestEpisodes.L().intValue() == 0) {
                        bVar2.g(latestEpisodes, i10);
                        return;
                    } else if (a6.l0.f(cVar2) == 1 && latestEpisodes.L().intValue() == 0) {
                        bVar2.g(latestEpisodes, i10);
                        return;
                    } else {
                        t8.d.h(context2);
                        return;
                    }
                }
                if (eVar3.b().f1() == null || !android.support.v4.media.session.i.s(eVar3, "clickcounter")) {
                    bVar2.i(i10, latestEpisodes, "serie");
                    return;
                }
                x5.b.b(context2);
                if (x5.b.f80615a == eVar3.b().K()) {
                    bVar2.i(i10, latestEpisodes, "serie");
                } else {
                    x5.b.a(context2);
                    bVar2.g(latestEpisodes, i10);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        int i10 = s5.s2.k;
        s5.s2 s2Var = (s5.s2) ViewDataBinding.inflateInternal(from, R.layout.item_episodes_genres, viewGroup, false, DataBindingUtil.getDefaultComponent());
        t8.b bVar = this.f6763v;
        s2Var.a(bVar);
        bVar.f78935b.set(Boolean.valueOf(this.f6756o.b().u0() == 1));
        t8.u.y(viewGroup.getContext().getApplicationContext(), (CardView) s2Var.getRoot().findViewById(R.id.cardViewlayout), Boolean.TRUE.equals(bVar.f78935b.get()));
        return new b(s2Var);
    }
}
