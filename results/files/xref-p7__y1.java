package p7;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.paging.PagedListAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.ProxyConfig;
import com.amazon.device.ads.DtbConstants;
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
import java.util.Iterator;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import s5.b7;

/* loaded from: classes7.dex */
public final class y1 extends PagedListAdapter<Media, b> {

    /* renamed from: s, reason: collision with root package name */
    public static final a f73192s = new a();

    /* renamed from: i, reason: collision with root package name */
    public MaxInterstitialAd f73193i;

    /* renamed from: j, reason: collision with root package name */
    public final r5.m f73194j;
    public final h0 k;

    /* renamed from: l, reason: collision with root package name */
    public final h7.c f73195l;

    /* renamed from: m, reason: collision with root package name */
    public final h7.e f73196m;
    public final Context n;

    /* renamed from: o, reason: collision with root package name */
    public final h7.g f73197o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f73198p;

    /* renamed from: q, reason: collision with root package name */
    public String f73199q;

    /* renamed from: r, reason: collision with root package name */
    public i1.b f73200r;

    public class a extends DiffUtil.ItemCallback<Media> {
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

    public class b extends RecyclerView.ViewHolder {

        /* renamed from: b, reason: collision with root package name */
        public final b7 f73201b;

        public b(@NonNull b7 b7Var) {
            super(b7Var.getRoot());
            this.f73201b = b7Var;
        }

        public static void b(b bVar, Media media) {
            y1 y1Var = y1.this;
            ((EasyPlexMainPlayer) y1Var.k).a0();
            h7.e eVar = y1Var.f73196m;
            String X = eVar.b().X();
            Context context = y1Var.n;
            if (context.getString(R.string.applovin).equals(X)) {
                y1Var.f73193i.showAd();
                y1Var.f73193i.setListener(new b2(bVar, media));
                return;
            }
            boolean equals = context.getString(R.string.vungle).equals(X);
            h0 h0Var = y1Var.k;
            if (equals) {
                ((EasyPlexMainPlayer) h0Var).a0();
                ((q7.a) ((EasyPlexMainPlayer) context).K()).k0(false);
                Vungle.playAd(eVar.b().f2(), new AdConfig(), new c2(bVar, media));
                return;
            }
            if (context.getString(R.string.ironsource).equals(X)) {
                ((EasyPlexMainPlayer) h0Var).a0();
                ((q7.a) ((EasyPlexMainPlayer) context).K()).k0(false);
                LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(eVar.b().V0());
                levelPlayInterstitialAd.setListener(new x1(y1Var, levelPlayInterstitialAd, media));
                levelPlayInterstitialAd.loadAd();
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    return;
                } else {
                    x5.b.c(context);
                    y1Var.d(media);
                    return;
                }
            }
            if (context.getString(R.string.unityads).equals(X)) {
                ((EasyPlexMainPlayer) h0Var).a0();
                ((q7.a) ((EasyPlexMainPlayer) context).K()).k0(false);
                if (eVar.b().P1() == null) {
                    t8.u.a(context, context.getString(R.string.rewards_ads_not_ready));
                    return;
                }
                UnityAds.load(eVar.b().P1(), new w1(y1Var, media));
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    return;
                } else {
                    x5.b.c(context);
                    y1Var.d(media);
                    return;
                }
            }
            if (context.getString(R.string.admob).equals(X)) {
                ((EasyPlexMainPlayer) h0Var).a0();
                InterstitialAd.load(context, eVar.b().o(), new AdRequest.Builder().build(), new v1(y1Var, media));
                return;
            }
            if (context.getString(R.string.facebook).equals(X)) {
                com.facebook.ads.InterstitialAd interstitialAd = new com.facebook.ads.InterstitialAd(context, eVar.b().l());
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new t1(y1Var, interstitialAd, media)).build());
                return;
            }
            if (!context.getString(R.string.appodeal).equals(X)) {
                if (context.getString(R.string.wortise).equals(X)) {
                    com.wortise.res.interstitial.InterstitialAd interstitialAd2 = new com.wortise.res.interstitial.InterstitialAd(context, eVar.b().p2());
                    interstitialAd2.loadAd();
                    interstitialAd2.setListener(new a2(bVar, media, interstitialAd2));
                    return;
                }
                return;
            }
            Appodeal.show((EasyPlexMainPlayer) context, 3);
            Appodeal.setInterstitialCallbacks(new u1(y1Var, media));
            if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                Toast.makeText(context, "Loading ad, please wait...", 1).show();
            } else {
                x5.b.c(context);
                y1Var.d(media);
            }
        }
    }

    public y1(Context context, h0 h0Var, h7.c cVar, h7.e eVar, h7.g gVar, r5.m mVar) {
        super(f73192s);
        this.f73198p = false;
        this.n = context;
        this.k = h0Var;
        this.f73195l = cVar;
        this.f73196m = eVar;
        this.f73197o = gVar;
        this.f73194j = mVar;
    }

    public static void c(y1 y1Var) {
        Context context = y1Var.n;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        t8.d.c(context, "If you are using any Ad-blockers like Adguard DNS or DNS ad-blockers etc, Please Disable Ad-blocker and Restart app then Try again.");
    }

    public final void d(Media media) {
        String checkSecureEnvi;
        this.f73198p = false;
        ((EasyPlexMainPlayer) this.k).f58150q.f75008t.setVisibility(8);
        Context context = this.n;
        EasyPlexMainPlayer easyPlexMainPlayer = (EasyPlexMainPlayer) context;
        easyPlexMainPlayer.T();
        easyPlexMainPlayer.P();
        h7.e eVar = this.f73196m;
        if (eVar.b().A1() == 1) {
            String[] strArr = new String[media.h0().get(0).a().get(0).q().size()];
            for (int i2 = 0; i2 < media.h0().get(0).a().get(0).q().size(); i2++) {
                if (eVar.b().A0() == 1) {
                    strArr[i2] = media.h0().get(0).a().get(0).q().get(i2).D() + " - " + media.h0().get(0).a().get(0).q().get(i2).A();
                } else {
                    strArr[i2] = media.h0().get(0).a().get(0).q().get(i2).D();
                }
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.MyAlertDialogTheme);
            builder.setTitle(context.getString(R.string.select_qualities));
            builder.setCancelable(true);
            builder.setItems(strArr, new m8.n(1, this, media));
            builder.show();
        } else {
            if (media.h0().get(0).a().get(0).q().get(0).y() != null && !media.h0().get(0).a().get(0).q().get(0).y().isEmpty()) {
                t8.c.f78949o = media.h0().get(0).a().get(0).q().get(0).y();
            }
            if (media.h0().get(0).a().get(0).q().get(0).G() != null && !media.h0().get(0).a().get(0).q().get(0).G().isEmpty()) {
                t8.c.f78950p = media.h0().get(0).a().get(0).q().get(0).G();
            }
            String valueOf = String.valueOf(media.h0().get(0).b());
            Integer j10 = a6.i0.j(media.h0().get(0).a().get(0));
            String k = media.h0().get(0).a().get(0).k();
            String valueOf2 = String.valueOf(media.h0().get(0).a().get(0).i());
            String d10 = media.h0().get(0).d();
            String d11 = media.h0().get(0).d();
            String valueOf3 = String.valueOf(media.h0().get(0).a().get(0).i());
            String o3 = media.h0().get(0).a().get(0).o();
            float parseFloat = Float.parseFloat(media.h0().get(0).a().get(0).r());
            String D = media.h0().get(0).a().get(0).q().get(0).D();
            StringBuilder q2 = a6.w0.q("S0", d10, ExifInterface.LONGITUDE_EAST);
            q2.append(media.h0().get(0).a().get(0).e());
            q2.append(" : ");
            q2.append(media.h0().get(0).a().get(0).k());
            String sb2 = q2.toString();
            String C = media.h0().get(0).a().get(0).q().get(0).C();
            String U = media.U();
            Integer g2 = media.h0().get(0).a().get(0).g();
            Integer n = media.h0().get(0).a().get(0).n();
            int z2 = media.h0().get(0).a().get(0).q().get(0).z();
            int q10 = media.h0().get(0).a().get(0).q().get(0).q();
            String s10 = media.h0().get(0).a().get(0).q().get(0).s();
            String r3 = media.h0().get(0).a().get(0).q().get(0).r();
            Iterator<Genre> it = media.G().iterator();
            while (it.hasNext()) {
                this.f73199q = it.next().getName();
            }
            if (media.h0().get(0).a().get(0).q().get(0).u() != 1) {
                if (media.h0().get(0).a().get(0).q().get(0).F() != 1) {
                    if (C.startsWith(ProxyConfig.MATCH_HTTP)) {
                        checkSecureEnvi = C;
                    } else {
                        String concat = DtbConstants.HTTPS.concat(C);
                        checkSecureEnvi = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                    }
                    if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
                        a7.i.p(checkSecureEnvi);
                    }
                    easyPlexMainPlayer.d0(k5.a.c(media.getId(), null, D, "1", sb2, checkSecureEnvi, o3, null, j10, d10, valueOf3, valueOf, k, d11, null, valueOf2, Integer.valueOf(media.V()), z2, media.K(), U, g2.intValue(), n.intValue(), this.f73199q, media.getName(), parseFloat, s10, r3, q10));
                    return;
                }
                this.f73200r = new i1.b(context);
                if (eVar.b().N0() != null && !m4.b.b(eVar)) {
                    i1.b.e = a6.n0.h(eVar, this.f73200r);
                }
                i1.b bVar = this.f73200r;
                String str = t8.c.k;
                bVar.getClass();
                i1.b.f66269d = str;
                i1.b bVar2 = this.f73200r;
                bVar2.f66272b = new s1(this, media, D, sb2, o3, j10, d10, valueOf3, valueOf, k, d11, valueOf2, z2, U, g2, n, parseFloat, s10, r3, q10);
                bVar2.b(C);
                return;
            }
            Intent intent = new Intent(context, (Class<?>) EmbedActivity.class);
            intent.putExtra("link", C);
            context.startActivity(intent);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i2) {
        b bVar = (b) viewHolder;
        Media item = getItem(i2);
        Objects.requireNonNull(item);
        y1 y1Var = y1.this;
        Context context = y1Var.n;
        b7 b7Var = bVar.f73201b;
        t8.u.E(context, item.U(), b7Var.f74736b);
        if (!y1Var.f73198p) {
            h7.e eVar = y1Var.f73196m;
            String X = eVar.b().X();
            Context context2 = y1Var.n;
            if (context2.getString(R.string.vungle).equals(X)) {
                Vungle.loadAd(eVar.b().f2(), new d2());
            } else if (context2.getString(R.string.applovin).equals(X)) {
                MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(eVar.b().D(), (EasyPlexMainPlayer) context2);
                y1Var.f73193i = maxInterstitialAd;
                maxInterstitialAd.loadAd();
            } else if (context2.getString(R.string.ironsource).equals(X)) {
                eVar.b();
            }
            y1Var.f73198p = true;
        }
        int V = item.V();
        TextView textView = b7Var.f74737c;
        if (V == 1) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        b7Var.f74738d.setOnClickListener(new a6.v(6, bVar, item));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        int i10 = b7.f;
        return new b((b7) ViewDataBinding.inflateInternal(from, R.layout.row_player_movies_list, viewGroup, false, DataBindingUtil.getDefaultComponent()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.f73198p = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow((b) viewHolder);
        this.f73198p = false;
    }
}
