package p7;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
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
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.appodeal.ads.Appodeal;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.movieblast.R;
import com.movieblast.data.local.entity.Media;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Vungle;
import org.jetbrains.annotations.NotNull;
import s5.y6;

/* loaded from: classes7.dex */
public final class j2 extends PagedListAdapter<Media, b> {

    /* renamed from: p, reason: collision with root package name */
    public static final a f72968p = new a();

    /* renamed from: i, reason: collision with root package name */
    public MaxInterstitialAd f72969i;

    /* renamed from: j, reason: collision with root package name */
    public final h0 f72970j;
    public final h7.c k;

    /* renamed from: l, reason: collision with root package name */
    public final h7.e f72971l;

    /* renamed from: m, reason: collision with root package name */
    public final Context f72972m;
    public final h7.g n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f72973o;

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
        public final y6 f72974b;

        public b(@NonNull y6 y6Var) {
            super(y6Var.getRoot());
            this.f72974b = y6Var;
        }

        public final void b(Media media) {
            j2 j2Var = j2.this;
            ((EasyPlexMainPlayer) j2Var.f72970j).a0();
            h7.e eVar = j2Var.f72971l;
            String X = eVar.b().X();
            Context context = j2Var.f72972m;
            boolean equals = context.getString(R.string.applovin).equals(X);
            h0 h0Var = j2Var.f72970j;
            if (equals) {
                ((EasyPlexMainPlayer) h0Var).a0();
                j2Var.f72969i.showAd();
                j2Var.f72969i.setListener(new l2(this, media));
                return;
            }
            if (context.getString(R.string.vungle).equals(X)) {
                ((EasyPlexMainPlayer) h0Var).a0();
                ((q7.a) ((EasyPlexMainPlayer) context).K()).k0(false);
                Vungle.loadAd(eVar.b().f2(), new n2());
                Vungle.playAd(eVar.b().f2(), new AdConfig(), new o2(this, media));
                return;
            }
            if (context.getString(R.string.ironsource).equals(X)) {
                ((EasyPlexMainPlayer) h0Var).a0();
                ((q7.a) ((EasyPlexMainPlayer) context).K()).k0(false);
                LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(eVar.b().V0());
                levelPlayInterstitialAd.setListener(new m2(this, levelPlayInterstitialAd, media));
                levelPlayInterstitialAd.loadAd();
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    return;
                } else {
                    x5.b.c(context);
                    j2Var.d(media);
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
                UnityAds.load(eVar.b().P1(), new i2(j2Var, media));
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    return;
                } else {
                    x5.b.c(context);
                    j2Var.d(media);
                    return;
                }
            }
            if (context.getString(R.string.admob).equals(X)) {
                ((EasyPlexMainPlayer) h0Var).a0();
                ((q7.a) ((EasyPlexMainPlayer) context).K()).k0(false);
                InterstitialAd.load(context, eVar.b().o(), new AdRequest.Builder().build(), new h2(j2Var, media));
                return;
            }
            if (context.getString(R.string.facebook).equals(X)) {
                ((EasyPlexMainPlayer) h0Var).a0();
                ((q7.a) ((EasyPlexMainPlayer) context).K()).k0(false);
                com.facebook.ads.InterstitialAd interstitialAd = new com.facebook.ads.InterstitialAd(context, eVar.b().l());
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new f2(j2Var, interstitialAd, media)).build());
                return;
            }
            if (!context.getString(R.string.appodeal).equals(X)) {
                if (context.getString(R.string.wortise).equals(X)) {
                    com.wortise.res.interstitial.InterstitialAd interstitialAd2 = new com.wortise.res.interstitial.InterstitialAd(context, eVar.b().p2());
                    interstitialAd2.loadAd();
                    interstitialAd2.setListener(new k2(this, media, interstitialAd2));
                    return;
                }
                return;
            }
            ((EasyPlexMainPlayer) h0Var).a0();
            EasyPlexMainPlayer easyPlexMainPlayer = (EasyPlexMainPlayer) context;
            ((q7.a) easyPlexMainPlayer.K()).k0(false);
            Appodeal.show(easyPlexMainPlayer, 3);
            Appodeal.setInterstitialCallbacks(new at.b0(j2Var, media));
            if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                Toast.makeText(context, "Loading ad, please wait...", 1).show();
            } else {
                x5.b.c(context);
                j2Var.d(media);
            }
        }
    }

    public j2(Context context, h0 h0Var, h7.c cVar, h7.e eVar, h7.g gVar) {
        super(f72968p);
        this.f72973o = false;
        this.f72972m = context;
        this.f72970j = h0Var;
        this.k = cVar;
        this.f72971l = eVar;
        this.n = gVar;
    }

    public static void c(j2 j2Var) {
        Context context = j2Var.f72972m;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        t8.d.c(context, "If you are using any Ad-blockers like Adguard DNS or DNS ad-blockers etc, Please Disable Ad-blocker and Restart app then Try again.");
    }

    public final void d(final Media media) {
        this.f72973o = false;
        EasyPlexMainPlayer easyPlexMainPlayer = (EasyPlexMainPlayer) this.f72970j;
        easyPlexMainPlayer.a0();
        easyPlexMainPlayer.f58150q.f75009u.setVisibility(8);
        h7.e eVar = this.f72971l;
        int b1 = eVar.b().b1();
        Context context = this.f72972m;
        if (b1 != 1) {
            if (media.M() == null || media.M().isEmpty()) {
                t8.d.e(context);
                return;
            }
            if (media.z() == 1) {
                e(media.M());
                return;
            }
            EasyPlexMainPlayer easyPlexMainPlayer2 = (EasyPlexMainPlayer) context;
            easyPlexMainPlayer2.d0(k5.a.c(media.getId(), null, null, "streaming", media.getName(), media.M(), media.U(), null, null, null, null, null, null, null, null, null, Integer.valueOf(media.A0()), 0, null, null, 0, 0, null, null, 0.0f, null, null, 0));
            return;
        }
        if (media.y0() == null || media.y0().isEmpty()) {
            t8.d.e(context);
            return;
        }
        if (eVar.b().A1() == 1) {
            String[] strArr = new String[media.y0().size()];
            for (int i2 = 0; i2 < media.y0().size(); i2++) {
                strArr[i2] = media.y0().get(i2).l() + " - " + media.y0().get(i2).h();
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.MyAlertDialogTheme);
            builder.setTitle(context.getString(R.string.select_qualities));
            builder.setCancelable(true);
            builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: p7.e2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    j2 j2Var = j2.this;
                    j2Var.getClass();
                    Media media2 = media;
                    if (media2.y0().get(i10).f() != null && !media2.y0().get(i10).f().isEmpty()) {
                        t8.c.f78949o = media2.y0().get(i10).f();
                    }
                    if (media2.y0().get(i10).n() != null && !media2.y0().get(i10).n().isEmpty()) {
                        t8.c.f78950p = media2.y0().get(i10).n();
                    }
                    if (media2.y0().get(i10).d() == 1) {
                        j2Var.e(media2.y0().get(i10).i());
                        return;
                    }
                    String U = media2.U();
                    ((EasyPlexMainPlayer) j2Var.f72972m).d0(k5.a.c(media2.getId(), null, null, "streaming", media2.getName(), media2.y0().get(i10).i(), U, null, null, null, null, null, null, null, null, null, Integer.valueOf(media2.A0()), media2.y0().get(i10).g(), null, null, 0, 0, null, null, 0.0f, media2.y0().get(i10).c(), media2.y0().get(i10).b(), media2.y0().get(i10).a()));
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
            e(media.y0().get(0).i());
            return;
        }
        EasyPlexMainPlayer easyPlexMainPlayer3 = (EasyPlexMainPlayer) context;
        easyPlexMainPlayer3.d0(k5.a.c(media.getId(), null, null, "streaming", media.getName(), media.y0().get(0).i(), media.U(), null, null, null, null, null, null, null, null, null, Integer.valueOf(media.A0()), media.y0().get(0).g(), null, null, 0, 0, null, null, 0.0f, media.y0().get(0).c(), media.y0().get(0).b(), media.y0().get(0).a()));
    }

    public final void e(String str) {
        Context context = this.f72972m;
        Intent intent = new Intent(context, (Class<?>) EmbedActivity.class);
        intent.putExtra("link", str);
        context.startActivity(intent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i2) {
        b bVar = (b) viewHolder;
        Media item = getItem(i2);
        bVar.getClass();
        String U = item.U();
        j2 j2Var = j2.this;
        y6 y6Var = bVar.f72974b;
        if (U != null) {
            t8.u.E(j2Var.f72972m, item.U(), y6Var.f75613c);
        } else {
            t8.u.E(j2Var.f72972m, item.q(), y6Var.f75613c);
        }
        y6Var.f.setText(item.getName());
        y6Var.f75614d.setText(item.S());
        if (!j2Var.f72973o) {
            h7.e eVar = j2Var.f72971l;
            String X = eVar.b().X();
            Context context = j2Var.f72972m;
            if (context.getString(R.string.vungle).equals(X)) {
                Vungle.loadAd(eVar.b().f2(), new p2());
            } else if (context.getString(R.string.applovin).equals(X)) {
                MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(eVar.b().D(), (EasyPlexMainPlayer) context);
                j2Var.f72969i = maxInterstitialAd;
                maxInterstitialAd.loadAd();
            } else if (context.getString(R.string.ironsource).equals(X)) {
                eVar.b();
            }
            j2Var.f72973o = true;
        }
        y6Var.f75612b.setOnClickListener(new c7.g1(4, bVar, item));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        int i10 = y6.f75611g;
        return new b((y6) ViewDataBinding.inflateInternal(from, R.layout.row_player_livetv, viewGroup, false, DataBindingUtil.getDefaultComponent()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.f72973o = false;
        Appodeal.destroy(4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow((b) viewHolder);
        this.f72973o = false;
        Appodeal.destroy(4);
    }
}
