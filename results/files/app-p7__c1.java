package p7;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.paging.PagedListAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.ProxyConfig;
import com.amazon.device.ads.DtbConstants;
import com.applovin.impl.qv;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.appodeal.ads.Appodeal;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.movieblast.R;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.genres.Genre;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Vungle;
import i1.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import s5.b7;

/* loaded from: classes7.dex */
public final class c1 extends PagedListAdapter<Media, d> {

    /* renamed from: r, reason: collision with root package name */
    public static final c f72842r = new c();

    /* renamed from: i, reason: collision with root package name */
    public MaxInterstitialAd f72843i;

    /* renamed from: j, reason: collision with root package name */
    public final h0 f72844j;
    public final h7.c k;

    /* renamed from: l, reason: collision with root package name */
    public final h7.e f72845l;

    /* renamed from: m, reason: collision with root package name */
    public final Context f72846m;
    public final h7.g n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f72847o;

    /* renamed from: p, reason: collision with root package name */
    public String f72848p;

    /* renamed from: q, reason: collision with root package name */
    public final r5.m f72849q;

    public class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Media f72850a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f72851b;

        public a(Media media, int i2) {
            this.f72850a = media;
            this.f72851b = i2;
        }

        @Override // i1.b.a
        public final void a(ArrayList<k1.a> arrayList, boolean z2) {
            int i2 = this.f72851b;
            c1 c1Var = c1.this;
            Media media = this.f72850a;
            if (!z2) {
                k5.a c2 = k5.a.c(media.getId(), null, media.y0().get(i2).l(), "0", media.p0(), arrayList.get(0).f68415c, media.q(), null, null, null, null, null, null, null, null, null, Integer.valueOf(media.V()), media.y0().get(i2).g(), media.K(), media.U(), media.H().intValue(), media.i0().intValue(), c1Var.f72848p, null, media.C0(), media.y0().get(i2).c(), media.y0().get(i2).b(), media.y0().get(i2).a());
                c1Var.getClass();
                ((EasyPlexMainPlayer) c1Var.f72846m).d0(c2);
            } else {
                if (arrayList == null) {
                    Toast.makeText(c1Var.f72846m, "NULL", 0).show();
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    charSequenceArr[i10] = arrayList.get(i10).f68414b;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(c1Var.f72846m, R.style.MyAlertDialogTheme);
                builder.setTitle(c1Var.f72846m.getString(R.string.select_qualities));
                builder.setCancelable(true);
                builder.setItems(charSequenceArr, new p7.b(this, media, i2, arrayList));
                builder.show();
            }
        }

        @Override // i1.b.a
        public final void onError() {
            Toast.makeText(c1.this.f72846m, "Error", 0).show();
        }
    }

    public class b implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Media f72853a;

        public b(Media media) {
            this.f72853a = media;
        }

        @Override // i1.b.a
        public final void a(ArrayList<k1.a> arrayList, boolean z2) {
            Media media = this.f72853a;
            c1 c1Var = c1.this;
            if (!z2) {
                c1Var.e(media, arrayList.get(0).f68415c);
                return;
            }
            if (arrayList == null) {
                Toast.makeText(c1Var.f72846m, "NULL", 0).show();
                return;
            }
            CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                charSequenceArr[i2] = arrayList.get(i2).f68414b;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(c1Var.f72846m, R.style.MyAlertDialogTheme);
            builder.setTitle(c1Var.f72846m.getString(R.string.select_qualities));
            builder.setCancelable(true);
            builder.setItems(charSequenceArr, new c7.w0(this, media, 2, arrayList));
            builder.show();
        }

        @Override // i1.b.a
        public final void onError() {
            Toast.makeText(c1.this.f72846m, "Error", 0).show();
        }
    }

    public class c extends DiffUtil.ItemCallback<Media> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        @SuppressLint({"DiffUtilEquals"})
        public final boolean areContentsTheSame(Media media, @NotNull Media media2) {
            return media.equals(media2);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(Media media, Media media2) {
            return media.getId().equals(media2.getId());
        }
    }

    public class d extends RecyclerView.ViewHolder {

        /* renamed from: b, reason: collision with root package name */
        public final b7 f72855b;

        public d(@NonNull b7 b7Var) {
            super(b7Var.getRoot());
            this.f72855b = b7Var;
        }

        public static void b(d dVar, Media media) {
            c1 c1Var = c1.this;
            ((EasyPlexMainPlayer) c1Var.f72844j).a0();
            h7.e eVar = c1Var.f72845l;
            String X = eVar.b().X();
            Context context = c1Var.f72846m;
            if (context.getString(R.string.applovin).equals(X)) {
                c1Var.f72843i.showAd();
                c1Var.f72843i.setListener(new k1(dVar, media));
                return;
            }
            if (context.getString(R.string.vungle).equals(X)) {
                Vungle.playAd(eVar.b().f2(), new AdConfig(), new l1(dVar, media));
                return;
            }
            if (context.getString(R.string.ironsource).equals(X)) {
                LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(eVar.b().V0());
                levelPlayInterstitialAd.setListener(new h1(c1Var, levelPlayInterstitialAd, media));
                levelPlayInterstitialAd.loadAd();
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    return;
                } else {
                    x5.b.c(context);
                    c1Var.d(media);
                    return;
                }
            }
            boolean equals = context.getString(R.string.unityads).equals(X);
            h0 h0Var = c1Var.f72844j;
            if (equals) {
                ((EasyPlexMainPlayer) h0Var).a0();
                ((q7.a) ((EasyPlexMainPlayer) context).K()).k0(false);
                if (eVar.b().P1() == null) {
                    t8.u.a(context, context.getString(R.string.rewards_ads_not_ready));
                    return;
                }
                UnityAds.load(eVar.b().P1(), new g1(c1Var, media));
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    return;
                } else {
                    x5.b.c(context);
                    c1Var.d(media);
                    return;
                }
            }
            if (context.getString(R.string.admob).equals(X)) {
                ((EasyPlexMainPlayer) h0Var).a0();
                InterstitialAd.load(context, eVar.b().o(), new AdRequest.Builder().build(), new f1(c1Var, media));
                return;
            }
            if (context.getString(R.string.facebook).equals(X)) {
                com.facebook.ads.InterstitialAd interstitialAd = new com.facebook.ads.InterstitialAd(context, eVar.b().l());
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new d1(c1Var, interstitialAd, media)).build());
                return;
            }
            if (!"Appodeal".equals(X)) {
                if (context.getString(R.string.wortise).equals(X)) {
                    com.wortise.res.interstitial.InterstitialAd interstitialAd2 = new com.wortise.res.interstitial.InterstitialAd(context, eVar.b().p2());
                    interstitialAd2.loadAd();
                    interstitialAd2.setListener(new j1(dVar, media, interstitialAd2));
                    return;
                }
                return;
            }
            Appodeal.show((EasyPlexMainPlayer) context, 3);
            Appodeal.setInterstitialCallbacks(new e1(c1Var, media));
            if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                Toast.makeText(context, "Loading ad, please wait...", 1).show();
            } else {
                x5.b.c(context);
                c1Var.d(media);
            }
        }
    }

    public c1(Context context, h0 h0Var, h7.c cVar, h7.e eVar, h7.g gVar, r5.m mVar) {
        super(f72842r);
        this.f72847o = false;
        this.f72846m = context;
        this.f72844j = h0Var;
        this.k = cVar;
        this.f72845l = eVar;
        this.n = gVar;
        this.f72849q = mVar;
    }

    public static void c(c1 c1Var) {
        Context context = c1Var.f72846m;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        t8.d.c(context, "If you are using any Ad-blockers like Adguard DNS or DNS ad-blockers etc, Please Disable Ad-blocker and Restart app then Try again.");
    }

    @SuppressLint({"StaticFieldLeak"})
    public final void d(Media media) {
        this.f72847o = false;
        ((EasyPlexMainPlayer) this.f72844j).a0();
        Context context = this.f72846m;
        EasyPlexMainPlayer easyPlexMainPlayer = (EasyPlexMainPlayer) context;
        easyPlexMainPlayer.T();
        easyPlexMainPlayer.P();
        h7.e eVar = this.f72845l;
        if (eVar.b().A1() == 1) {
            String[] strArr = new String[media.y0().size()];
            for (int i2 = 0; i2 < media.y0().size(); i2++) {
                if (eVar.b().A0() == 1) {
                    strArr[i2] = media.y0().get(i2).l() + " - " + media.y0().get(i2).h();
                } else {
                    strArr[i2] = media.y0().get(i2).l();
                }
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.MyAlertDialogTheme);
            builder.setTitle(context.getString(R.string.select_qualities));
            builder.setCancelable(true);
            builder.setItems(strArr, new qv(this, media, 1));
            builder.show();
            return;
        }
        if (media.y0().get(0).f() != null && !media.y0().get(0).f().isEmpty()) {
            t8.c.f78949o = media.y0().get(0).f();
        }
        if (media.y0().get(0).n() != null && !media.y0().get(0).n().isEmpty()) {
            t8.c.f78950p = media.y0().get(0).n();
        }
        Iterator<Genre> it = media.G().iterator();
        while (it.hasNext()) {
            this.f72848p = it.next().getName();
        }
        if (media.y0().get(0).d() == 1) {
            Intent intent = new Intent(context, (Class<?>) EmbedActivity.class);
            intent.putExtra("link", media.y0().get(0).i());
            intent.putExtra("movie", media);
            context.startActivity(intent);
            return;
        }
        if (media.y0().get(0).m() == 1) {
            i1.b bVar = new i1.b(context);
            if (eVar.b().N0() != null && !m4.b.b(eVar)) {
                i1.b.e = eVar.b().N0();
            }
            i1.b.f66269d = t8.c.k;
            bVar.f66272b = new b(media);
            bVar.b(media.y0().get(0).i());
            return;
        }
        String i10 = media.y0().get(0).i();
        if (!i10.startsWith(ProxyConfig.MATCH_HTTP)) {
            String concat = DtbConstants.HTTPS.concat(i10);
            i10 = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
        }
        if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
            a7.i.p(i10);
        }
        e(media, i10);
    }

    public final void e(Media media, String str) {
        String q2 = media.q();
        ((EasyPlexMainPlayer) this.f72846m).d0(k5.a.c(media.getId(), null, media.y0().get(0).l(), "0", media.p0(), str, q2, null, null, null, null, null, null, null, null, null, Integer.valueOf(media.V()), media.y0().get(0).g(), media.K(), media.U(), media.H().intValue(), media.i0().intValue(), this.f72848p, null, media.C0(), media.y0().get(0).c(), media.y0().get(0).b(), media.y0().get(0).a()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i2) {
        d dVar = (d) viewHolder;
        Media item = getItem(i2);
        Objects.requireNonNull(item);
        c1 c1Var = c1.this;
        Context context = c1Var.f72846m;
        b7 b7Var = dVar.f72855b;
        t8.u.E(context, item.U(), b7Var.f74736b);
        if (!c1Var.f72847o) {
            h7.e eVar = c1Var.f72845l;
            String X = eVar.b().X();
            Context context2 = c1Var.f72846m;
            if (context2.getString(R.string.vungle).equals(X)) {
                Vungle.loadAd(eVar.b().f2(), new m1());
            } else if (context2.getString(R.string.applovin).equals(X)) {
                MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(eVar.b().D(), (EasyPlexMainPlayer) context2);
                c1Var.f72843i = maxInterstitialAd;
                maxInterstitialAd.loadAd();
            } else if (context2.getString(R.string.ironsource).equals(X)) {
                eVar.b();
            }
            c1Var.f72847o = true;
        }
        b7Var.f74738d.setOnClickListener(new a6.k(7, dVar, item));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        int i10 = b7.f;
        return new d((b7) ViewDataBinding.inflateInternal(from, R.layout.row_player_movies_list, viewGroup, false, DataBindingUtil.getDefaultComponent()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.f72847o = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow((d) viewHolder);
        this.f72847o = false;
    }
}
