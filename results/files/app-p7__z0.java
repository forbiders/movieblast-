package p7;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.ProxyConfig;
import com.amazon.device.ads.DtbConstants;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.appodeal.ads.Appodeal;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.movieblast.R;
import com.movieblast.data.local.entity.History;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Vungle;
import java.util.List;
import p7.z0;
import s5.w6;

/* loaded from: classes7.dex */
public final class z0 extends RecyclerView.Adapter<a> {

    /* renamed from: i, reason: collision with root package name */
    public MaxInterstitialAd f73206i;

    /* renamed from: j, reason: collision with root package name */
    public List<h5.a> f73207j;
    public final String k;

    /* renamed from: l, reason: collision with root package name */
    public final String f73208l;

    /* renamed from: m, reason: collision with root package name */
    public final String f73209m;
    public final String n;

    /* renamed from: o, reason: collision with root package name */
    public final h0 f73210o;

    /* renamed from: p, reason: collision with root package name */
    public final h7.c f73211p;

    /* renamed from: q, reason: collision with root package name */
    public final h7.e f73212q;

    /* renamed from: r, reason: collision with root package name */
    public final h7.g f73213r;

    /* renamed from: t, reason: collision with root package name */
    public final r5.m f73215t;

    /* renamed from: u, reason: collision with root package name */
    public final Context f73216u;

    /* renamed from: v, reason: collision with root package name */
    public History f73217v;

    /* renamed from: s, reason: collision with root package name */
    public boolean f73214s = false;

    /* renamed from: w, reason: collision with root package name */
    public final sm.a f73218w = new sm.a();

    public class a extends RecyclerView.ViewHolder {

        /* renamed from: b, reason: collision with root package name */
        public final w6 f73219b;

        public a(@NonNull w6 w6Var) {
            super(w6Var.getRoot());
            this.f73219b = w6Var;
        }

        public static void b(a aVar) {
            z0 z0Var = z0.this;
            Context context = z0Var.f73216u;
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return;
            }
            t8.d.c(z0Var.f73216u, "If you are using any Ad-blockers like Adguard DNS or DNS ad-blockers etc, Please Disable Ad-blocker and Restart app then Try again.");
        }

        @SuppressLint({"StaticFieldLeak"})
        public final void c(final h5.a aVar, final int i2, final Context context) {
            z0 z0Var = z0.this;
            z0Var.f73214s = false;
            ((EasyPlexMainPlayer) z0Var.f73210o).f58150q.f75007s.setVisibility(8);
            EasyPlexMainPlayer easyPlexMainPlayer = (EasyPlexMainPlayer) context;
            easyPlexMainPlayer.V();
            easyPlexMainPlayer.P();
            h7.e eVar = z0Var.f73212q;
            if (eVar.b().A1() == 1) {
                String[] strArr = new String[aVar.q().size()];
                for (int i10 = 0; i10 < aVar.q().size(); i10++) {
                    strArr[i10] = eVar.b().A0() == 1 ? aVar.q().get(i10).D() + " - " + aVar.q().get(i10).A() : aVar.q().get(i10).D();
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.MyAlertDialogTheme);
                builder.setTitle(context.getString(R.string.select_qualities));
                builder.setCancelable(true);
                builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: p7.j0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        z0.a aVar2 = this;
                        aVar2.getClass();
                        h5.a aVar3 = aVar;
                        int u2 = aVar3.q().get(i11).u();
                        z0 z0Var2 = z0.this;
                        if (u2 == 1) {
                            String C = aVar3.q().get(i11).C();
                            Intent intent = new Intent(z0Var2.f73216u, (Class<?>) EmbedActivity.class);
                            intent.putExtra("link", C);
                            z0Var2.f73216u.startActivity(intent);
                            return;
                        }
                        int F = aVar3.q().get(i11).F();
                        int i12 = i2;
                        if (F != 1) {
                            String C2 = aVar3.q().get(i11).C();
                            if (!C2.startsWith(ProxyConfig.MATCH_HTTP)) {
                                String concat = DtbConstants.HTTPS.concat(C2);
                                C2 = (z0Var2.f73212q.b().f1() == null || !android.support.v4.media.session.i.s(z0Var2.f73212q, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                            }
                            if (z0Var2.f73212q.b().f1() != null && android.support.v4.media.session.i.s(z0Var2.f73212q, "linkcheck")) {
                                a7.i.p(C2);
                            }
                            aVar2.e(i12, aVar3, aVar3.q().get(i11), C2);
                            return;
                        }
                        Context context2 = context;
                        i1.b bVar = new i1.b(context2);
                        if (z0Var2.f73212q.b().N0() != null) {
                            h7.e eVar2 = z0Var2.f73212q;
                            if (!m4.b.b(eVar2)) {
                                i1.b.e = eVar2.b().N0();
                            }
                        }
                        i1.b.f66269d = t8.c.k;
                        bVar.f66272b = new n0(aVar2, context2, aVar3, i12, i11);
                        bVar.b(aVar3.q().get(i11).C());
                    }
                });
                builder.show();
                return;
            }
            String C = aVar.q().get(0).C();
            if (aVar.q().get(0).u() == 1) {
                Intent intent = new Intent(z0Var.f73216u, (Class<?>) EmbedActivity.class);
                intent.putExtra("link", C);
                z0Var.f73216u.startActivity(intent);
                return;
            }
            if (aVar.q().get(0).F() == 1) {
                i1.b bVar = new i1.b(context);
                if (eVar.b().N0() != null && !m4.b.b(eVar)) {
                    i1.b.e = eVar.b().N0();
                }
                i1.b.f66269d = t8.c.k;
                bVar.f66272b = new o0(i2, context, aVar, this);
                bVar.b(aVar.q().get(0).C());
                return;
            }
            String C2 = aVar.q().get(0).C();
            if (!C2.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat = DtbConstants.HTTPS.concat(C2);
                C2 = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
            }
            if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
                a7.i.p(C2);
            }
            e(i2, aVar, aVar.q().get(0), C2);
        }

        public final void d(h5.a aVar, int i2, Context context) {
            z0 z0Var = z0.this;
            String X = z0Var.f73212q.b().X();
            if (context.getString(R.string.applovin).equals(X)) {
                z0Var.f73206i.showAd();
                z0Var.f73206i.setListener(new r0(i2, context, aVar, this));
                return;
            }
            boolean equals = context.getString(R.string.vungle).equals(X);
            h7.e eVar = z0Var.f73212q;
            if (equals) {
                if (eVar.b().f2() == null) {
                    t8.u.a(context, context.getString(R.string.rewards_ads_not_ready));
                    return;
                } else {
                    Vungle.loadAd(eVar.b().f2(), new t0());
                    Vungle.playAd(eVar.b().f2(), new AdConfig(), new u0(i2, context, aVar, this));
                    return;
                }
            }
            if (context.getString(R.string.ironsource).equals(X)) {
                if (eVar.b().V0() == null) {
                    t8.u.a(context, context.getString(R.string.rewards_ads_not_ready));
                    return;
                }
                LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(eVar.b().V0());
                levelPlayInterstitialAd.setListener(new s0(this, levelPlayInterstitialAd, context, aVar, i2));
                levelPlayInterstitialAd.loadAd();
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    return;
                } else {
                    x5.b.c(context);
                    c(aVar, i2, context);
                    return;
                }
            }
            if (context.getString(R.string.unityads).equals(X)) {
                if (eVar.b().P1() == null) {
                    t8.u.a(context, context.getString(R.string.rewards_ads_not_ready));
                    return;
                }
                UnityAds.load(eVar.b().P1(), new v0(i2, context, aVar, this));
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    return;
                } else {
                    x5.b.c(context);
                    c(aVar, i2, context);
                    return;
                }
            }
            if (context.getString(R.string.admob).equals(X)) {
                if (eVar.b().o() == null) {
                    t8.u.a(context, context.getString(R.string.rewards_ads_not_ready));
                    return;
                } else {
                    InterstitialAd.load(context, eVar.b().o(), new AdRequest.Builder().build(), new x0(i2, context, aVar, this));
                    return;
                }
            }
            if (context.getString(R.string.facebook).equals(X)) {
                com.facebook.ads.InterstitialAd interstitialAd = new com.facebook.ads.InterstitialAd(context, eVar.b().l());
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new y0(this, interstitialAd, aVar, i2, context)).build());
                return;
            }
            if (!context.getString(R.string.appodeal).equals(X)) {
                if (context.getString(R.string.wortise).equals(X)) {
                    com.wortise.res.interstitial.InterstitialAd interstitialAd2 = new com.wortise.res.interstitial.InterstitialAd(context, eVar.b().p2());
                    interstitialAd2.loadAd();
                    interstitialAd2.setListener(new q0(this, aVar, i2, context, interstitialAd2));
                    return;
                }
                return;
            }
            Appodeal.show((EasyPlexMainPlayer) context, 3);
            Appodeal.setInterstitialCallbacks(new k0(i2, context, aVar, this));
            if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                Toast.makeText(context, "Loading ad, please wait...", 1).show();
            } else {
                x5.b.c(context);
                c(aVar, i2, context);
            }
        }

        public final void e(int i2, h5.a aVar, h5.b bVar, String str) {
            Integer j10 = a6.i0.j(aVar);
            String k = aVar.k();
            String o3 = aVar.o();
            String D = bVar.D();
            StringBuilder sb2 = new StringBuilder("S0");
            z0 z0Var = z0.this;
            sb2.append(z0Var.f73208l);
            sb2.append(ExifInterface.LONGITUDE_EAST);
            sb2.append(aVar.e());
            sb2.append(" : ");
            sb2.append(aVar.k());
            String sb3 = sb2.toString();
            int z2 = bVar.z();
            int q2 = bVar.q();
            String s10 = bVar.s();
            String r3 = bVar.r();
            float parseFloat = Float.parseFloat(aVar.r());
            String w2 = bVar.w();
            Integer valueOf = Integer.valueOf(i2);
            String w3 = bVar.w();
            Context context = z0Var.f73216u;
            k5.a c2 = k5.a.c(z0Var.k, null, D, "1", sb3, str, o3, null, j10, z0Var.f73208l, w2, z0Var.f73209m, k, z0Var.n, valueOf, w3, ((q7.a) ((EasyPlexMainPlayer) context).K()).b0(), z2, ((q7.a) ((EasyPlexMainPlayer) context).K()).t(), ((q7.a) ((EasyPlexMainPlayer) context).K()).O(), aVar.g().intValue(), aVar.n().intValue(), ((q7.a) ((EasyPlexMainPlayer) context).K()).P(), ((q7.a) ((EasyPlexMainPlayer) context).K()).U(), parseFloat, s10, r3, q2);
            z0Var.getClass();
            ((EasyPlexMainPlayer) context).d0(c2);
            String str2 = z0Var.k;
            History history = new History(str2, str2, o3, sb3, "", "");
            z0Var.f73217v = history;
            history.K1(Float.parseFloat(aVar.r()));
            z0Var.f73217v.f57415o0 = ((q7.a) ((EasyPlexMainPlayer) context).K()).U();
            z0Var.f73217v.o1(((q7.a) ((EasyPlexMainPlayer) context).K()).O());
            z0Var.f73217v.A1(sb3);
            z0Var.f73217v.F0(aVar.o());
            z0Var.f73217v.A0 = aVar.e();
            History history2 = z0Var.f73217v;
            history2.f57426z0 = z0Var.f73209m;
            history2.f57420t0 = "1";
            String str3 = z0Var.k;
            history2.B1(str3);
            History history3 = z0Var.f73217v;
            history3.B0 = i2;
            history3.E0 = bVar.w();
            z0Var.f73217v.C0 = aVar.k();
            z0Var.f73217v.G0 = bVar.w();
            History history4 = z0Var.f73217v;
            history4.F0 = str3;
            history4.D0 = z0Var.f73208l;
            history4.f57423w0 = z0Var.n;
            history4.d1(((q7.a) ((EasyPlexMainPlayer) context).K()).t());
            z0Var.f73217v.p1(((q7.a) ((EasyPlexMainPlayer) context).K()).b0().intValue());
            h7.c cVar = z0Var.f73211p;
            if (cVar.b().b() != null) {
                z0Var.f73217v.f57410j0 = String.valueOf(cVar.b().b());
            }
            z0Var.f73218w.b(new ym.a(new androidx.paging.e(this, 10)).d(jn.a.f68260b).a());
        }
    }

    public z0(String str, String str2, String str3, String str4, h0 h0Var, h7.c cVar, h7.e eVar, h7.g gVar, r5.m mVar, Context context) {
        this.k = str;
        this.f73208l = str2;
        this.f73209m = str3;
        this.n = str4;
        this.f73210o = h0Var;
        this.f73211p = cVar;
        this.f73212q = eVar;
        this.f73213r = gVar;
        this.f73215t = mVar;
        this.f73216u = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<h5.a> list = this.f73207j;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull a aVar, final int i2) {
        final a aVar2 = aVar;
        z0 z0Var = z0.this;
        final h5.a aVar3 = z0Var.f73207j.get(i2);
        w6 w6Var = aVar2.f73219b;
        ImageView imageView = w6Var.f75569c;
        String o3 = aVar3.o();
        Context context = z0Var.f73216u;
        t8.u.G(context, o3, imageView);
        boolean z2 = z0Var.f73214s;
        h7.e eVar = z0Var.f73212q;
        if (!z2) {
            String X = eVar.b().X();
            if (context.getString(R.string.vungle).equals(X)) {
                Vungle.loadAd(eVar.b().f2(), new l0());
            } else if (context.getString(R.string.applovin).equals(X)) {
                MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(eVar.b().D(), (EasyPlexMainPlayer) context);
                z0Var.f73206i = maxInterstitialAd;
                maxInterstitialAd.loadAd();
            } else if (context.getString(R.string.ironsource).equals(X)) {
                eVar.b();
            }
            z0Var.f73214s = true;
        }
        w6Var.f75571g.setText(aVar3.k());
        w6Var.f75570d.setText(aVar3.e() + " -");
        w6Var.f.setText(aVar3.l());
        int u12 = eVar.b().u1();
        r5.m mVar = z0Var.f73215t;
        if (u12 == 1) {
            mVar.f74035i.c(aVar3.i().intValue()).observe((EasyPlexMainPlayer) context, new f7.t(aVar2, aVar3, 1));
        } else {
            mVar.f74036j.p1(String.valueOf(aVar3.i()), eVar.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new p0(aVar2, aVar3));
        }
        w6Var.f75568b.setOnClickListener(new View.OnClickListener() { // from class: p7.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z0.a aVar4 = z0.a.this;
                z0 z0Var2 = z0.this;
                if (z0Var2.f73212q.b().w1() == 1) {
                    return;
                }
                h7.e eVar2 = z0Var2.f73212q;
                int M0 = eVar2.b().M0();
                h7.g gVar = z0Var2.f73213r;
                Context context2 = z0Var2.f73216u;
                if (M0 == 1 && gVar.b().a() == null) {
                    Toast.makeText(context2, R.string.you_must_be_logged_in_to_watch_the_stream, 0).show();
                    return;
                }
                h5.a aVar5 = aVar3;
                if (aVar5.d() != 1) {
                    Toast.makeText(context2, context2.getString(R.string.stream_is_currently_not_available_for_this_media), 0).show();
                    return;
                }
                if (aVar5.q().isEmpty()) {
                    t8.d.e(context2);
                    return;
                }
                EasyPlexMainPlayer easyPlexMainPlayer = (EasyPlexMainPlayer) context2;
                int intValue = ((q7.a) easyPlexMainPlayer.K()).b0().intValue();
                int i10 = i2;
                h7.c cVar = z0Var2.f73211p;
                if (intValue == 1 && a6.l0.f(cVar) == 1) {
                    gVar.b();
                    aVar4.c(aVar5, i10, context2);
                    return;
                }
                if (eVar2.b().i2() != 1 || ((q7.a) easyPlexMainPlayer.K()).b0().intValue() == 1 || a6.l0.f(cVar) != 0) {
                    if (eVar2.b().i2() == 0 && ((q7.a) easyPlexMainPlayer.K()).b0().intValue() == 0) {
                        aVar4.c(aVar5, i10, context2);
                        return;
                    } else if (a6.l0.f(cVar) == 1 && ((q7.a) easyPlexMainPlayer.K()).b0().intValue() == 0) {
                        aVar4.c(aVar5, i10, context2);
                        return;
                    } else {
                        t8.d.h(context2);
                        return;
                    }
                }
                if (eVar2.b().f1() == null || !android.support.v4.media.session.i.s(eVar2, "clickcounter")) {
                    aVar4.d(aVar5, i10, context2);
                    return;
                }
                x5.b.b(context2);
                if (x5.b.f80615a == eVar2.b().K()) {
                    aVar4.d(aVar5, i10, context2);
                } else {
                    x5.b.a(context2);
                    aVar4.c(aVar5, i10, context2);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        int i10 = w6.f75567j;
        return new a((w6) ViewDataBinding.inflateInternal(from, R.layout.row_player_episodes, viewGroup, false, DataBindingUtil.getDefaultComponent()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.f73214s = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(@NonNull a aVar) {
        super.onViewDetachedFromWindow(aVar);
        this.f73214s = false;
    }
}
