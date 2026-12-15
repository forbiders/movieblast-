package c7;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import c7.d;
import c7.n2;
import c7.n2.a.C0056a;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.cast.framework.CastSession;
import com.movieblast.R;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.episode.LatestEpisodes;
import com.movieblast.data.model.genres.Genre;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.ui.seriedetails.EpisodeDetailsActivity;
import com.movieblast.util.NativeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p7.o1;

/* loaded from: classes4.dex */
public final /* synthetic */ class o implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6971b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6972c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6973d;
    public final /* synthetic */ Object f;

    public /* synthetic */ o(Object obj, Object obj2, int i2, Object obj3) {
        this.f6971b = i2;
        this.f6972c = obj;
        this.f6973d = obj2;
        this.f = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, final int i2) {
        String checkSecureEnvi;
        String checkSecureEnvi2;
        switch (this.f6971b) {
            case 0:
                s sVar = (s) this.f6972c;
                sVar.getClass();
                c5.b bVar = (c5.b) this.f6973d;
                if (bVar.e().get(0).q().get(i2).y() != null && !bVar.e().get(0).q().get(i2).y().isEmpty()) {
                    t8.c.f78949o = bVar.e().get(0).q().get(i2).y();
                }
                if (bVar.e().get(0).q().get(i2).G() != null && !bVar.e().get(0).q().get(i2).G().isEmpty()) {
                    t8.c.f78950p = bVar.e().get(0).q().get(i2).G();
                }
                d.a aVar = sVar.f7080c;
                d dVar = d.this;
                LatestEpisodes latestEpisodes = (LatestEpisodes) this.f;
                dVar.f6597w = latestEpisodes.D();
                int u2 = bVar.e().get(0).q().get(i2).u();
                d dVar2 = d.this;
                if (u2 != 1) {
                    if (bVar.e().get(0).q().get(i2).F() != 1) {
                        CastSession i10 = a7.h.i(dVar2.f6590p);
                        if (i10 != null && i10.c()) {
                            d.a.c(aVar, latestEpisodes, bVar.e().get(0).q().get(i2).C());
                            break;
                        } else if (dVar2.f6592r.b().Y1() != 1) {
                            d.a.b(aVar, latestEpisodes, bVar.e().get(0).q().get(i2).C());
                            break;
                        } else {
                            Dialog dialog = new Dialog(dVar2.f6590p);
                            WindowManager.LayoutParams g2 = a6.j0.g(a6.b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
                            a6.k0.o(dialog, g2);
                            g2.gravity = 80;
                            g2.width = -1;
                            g2.height = -1;
                            LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
                            LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
                            LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
                            LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
                            linearLayout.setOnClickListener(new a6.t3(i2, 1, dialog, sVar, bVar, latestEpisodes));
                            linearLayout2.setOnClickListener(new a6.z0(sVar, bVar, i2, latestEpisodes, dialog, 1));
                            linearLayout4.setOnClickListener(new a6.a1(i2, 2, dialog, sVar, bVar, latestEpisodes));
                            linearLayout3.setOnClickListener(new a6.u3(sVar, latestEpisodes, bVar, i2, dialog));
                            dialog.show();
                            dialog.getWindow().setAttributes(g2);
                            dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.n(dialog, 3));
                            dialog.show();
                            dialog.getWindow().setAttributes(g2);
                            break;
                        }
                    } else {
                        String C = bVar.e().get(0).q().get(i2).C();
                        i1.b bVar2 = new i1.b(dVar2.f6590p);
                        bVar2.f66272b = new n(aVar, latestEpisodes);
                        bVar2.b(C);
                        break;
                    }
                } else {
                    Intent intent = new Intent(dVar2.f6590p, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", bVar.e().get(0).q().get(i2).C());
                    dVar2.f6590p.startActivity(intent);
                    break;
                }
                break;
            case 1:
                final n2.a aVar2 = (n2.a) this.f6972c;
                aVar2.getClass();
                final Media media = (Media) this.f6973d;
                final String valueOf = String.valueOf(media.h0().get(0).b());
                final Integer j10 = a6.i0.j(media.h0().get(0).a().get(0));
                final String k = media.h0().get(0).a().get(0).k();
                final String valueOf2 = String.valueOf(media.h0().get(0).a().get(0).p());
                final String d10 = media.h0().get(0).d();
                final String d11 = media.h0().get(0).d();
                final String valueOf3 = String.valueOf(media.h0().get(0).a().get(0).p());
                final String o3 = media.h0().get(0).a().get(0).o();
                StringBuilder q2 = a6.w0.q("S0", d10, ExifInterface.LONGITUDE_EAST);
                q2.append(media.h0().get(0).a().get(0).e());
                q2.append(" : ");
                q2.append(media.h0().get(0).a().get(0).k());
                final String sb2 = q2.toString();
                final String q10 = media.q();
                final Integer g9 = media.h0().get(0).a().get(0).g();
                final Integer n = media.h0().get(0).a().get(0).n();
                final float parseFloat = Float.parseFloat(media.h0().get(0).a().get(0).r());
                Iterator<Genre> it = media.G().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    n2 n2Var = n2.this;
                    if (!hasNext) {
                        if (media.h0().get(0).a().get(0).q().get(i2).u() != 1) {
                            int F = media.h0().get(0).a().get(0).q().get(i2).F();
                            CastSession castSession = (CastSession) this.f;
                            if (F != 1) {
                                if (castSession != null && castSession.c()) {
                                    String C2 = media.h0().get(0).a().get(0).q().get(i2).C();
                                    if (!C2.startsWith(ProxyConfig.MATCH_HTTP)) {
                                        String concat = DtbConstants.HTTPS.concat(C2);
                                        C2 = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                                    }
                                    aVar2.h(media.h0().get(0).a().get(0), castSession, C2, media);
                                    break;
                                } else if (n2Var.f6908u.b().Y1() != 1) {
                                    String C3 = media.h0().get(0).a().get(0).q().get(i2).C();
                                    if (C3.startsWith(ProxyConfig.MATCH_HTTP)) {
                                        checkSecureEnvi = C3;
                                    } else {
                                        String concat2 = DtbConstants.HTTPS.concat(C3);
                                        checkSecureEnvi = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                                    }
                                    if (n2Var.f6908u.b().f1() != null && android.support.v4.media.session.i.s(n2Var.f6908u, "linkcheck")) {
                                        a7.i.p(checkSecureEnvi);
                                    }
                                    n2Var.f6903p = k5.a.c(media.getId(), null, media.h0().get(0).a().get(0).q().get(i2).D(), "anime", sb2, checkSecureEnvi, o3, null, j10, d10, valueOf3, valueOf, k, d11, null, valueOf2, Integer.valueOf(media.V()), media.h0().get(0).a().get(0).q().get(i2).z(), null, q10, g9.intValue(), n.intValue(), n2Var.E, media.getName(), parseFloat, media.h0().get(0).a().get(0).q().get(i2).s(), media.h0().get(0).a().get(0).q().get(i2).r(), media.h0().get(0).a().get(0).q().get(i2).q());
                                    Intent intent2 = new Intent(n2Var.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                                    intent2.putExtra("easyplex_media_key", n2Var.f6903p);
                                    intent2.putExtra("movie", media);
                                    n2Var.f6910w.startActivity(intent2);
                                    break;
                                } else {
                                    final Dialog dialog2 = new Dialog(n2Var.f6910w);
                                    WindowManager.LayoutParams g10 = a6.j0.g(a6.b3.d(dialog2, 1, R.layout.dialog_bottom_stream, false), 0);
                                    a6.k0.o(dialog2, g10);
                                    g10.gravity = 80;
                                    g10.width = -1;
                                    g10.height = -1;
                                    LinearLayout linearLayout5 = (LinearLayout) dialog2.findViewById(R.id.vlc);
                                    LinearLayout linearLayout6 = (LinearLayout) dialog2.findViewById(R.id.mxPlayer);
                                    LinearLayout linearLayout7 = (LinearLayout) dialog2.findViewById(R.id.easyplexPlayer);
                                    LinearLayout linearLayout8 = (LinearLayout) dialog2.findViewById(R.id.webCast);
                                    String C4 = media.h0().get(0).a().get(0).q().get(i2).C();
                                    if (C4.startsWith(ProxyConfig.MATCH_HTTP)) {
                                        checkSecureEnvi2 = C4;
                                    } else {
                                        String concat3 = DtbConstants.HTTPS.concat(C4);
                                        checkSecureEnvi2 = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : x5.d.a(concat3);
                                    }
                                    if (n2Var.f6908u.b().f1() != null && android.support.v4.media.session.i.s(n2Var.f6908u, "linkcheck")) {
                                        a7.i.p(checkSecureEnvi2);
                                    }
                                    linearLayout5.setOnClickListener(new t1(1, dialog2, aVar2, media, checkSecureEnvi2));
                                    linearLayout6.setOnClickListener(new u1(aVar2, checkSecureEnvi2, media, dialog2));
                                    linearLayout8.setOnClickListener(new j(aVar2, checkSecureEnvi2, media, dialog2, 1));
                                    final String str = checkSecureEnvi2;
                                    linearLayout7.setOnClickListener(new View.OnClickListener() { // from class: c7.d2
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            n2.a aVar3 = n2.a.this;
                                            aVar3.getClass();
                                            Media media2 = media;
                                            String id2 = media2.getId();
                                            List<h5.b> q11 = media2.h0().get(0).a().get(0).q();
                                            int i11 = i2;
                                            String D = q11.get(i11).D();
                                            Integer valueOf4 = Integer.valueOf(media2.V());
                                            int z2 = media2.h0().get(0).a().get(0).q().get(i11).z();
                                            int intValue = g9.intValue();
                                            int intValue2 = n.intValue();
                                            n2 n2Var2 = n2.this;
                                            String str2 = n2Var2.E;
                                            String name = media2.getName();
                                            String s10 = media2.h0().get(0).a().get(0).q().get(i11).s();
                                            String r3 = media2.h0().get(0).a().get(0).q().get(i11).r();
                                            int q12 = media2.h0().get(0).a().get(0).q().get(i11).q();
                                            n2Var2.f6903p = k5.a.c(id2, null, D, "anime", sb2, str, o3, null, j10, d10, valueOf3, valueOf, k, d11, null, valueOf2, valueOf4, z2, null, q10, intValue, intValue2, str2, name, parseFloat, s10, r3, q12);
                                            Intent intent3 = new Intent(n2Var2.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                                            intent3.putExtra("easyplex_media_key", n2Var2.f6903p);
                                            intent3.putExtra("movie", media2);
                                            n2Var2.f6910w.startActivity(intent3);
                                            dialog2.hide();
                                        }
                                    });
                                    dialog2.show();
                                    dialog2.getWindow().setAttributes(g10);
                                    dialog2.findViewById(R.id.bt_close).setOnClickListener(new a6.y(dialog2, 2));
                                    dialog2.show();
                                    dialog2.getWindow().setAttributes(g10);
                                    break;
                                }
                            } else {
                                i1.b bVar3 = n2Var.f6900l;
                                bVar3.f66272b = aVar2.new C0056a(castSession, media, i2, sb2, o3, j10, d10, valueOf3, valueOf, k, d11, valueOf2, q10, g9, n, parseFloat);
                                bVar3.b(media.h0().get(0).a().get(0).q().get(i2).C());
                                break;
                            }
                        } else {
                            Intent intent3 = new Intent(n2Var.f6910w, (Class<?>) EmbedActivity.class);
                            intent3.putExtra("link", media.h0().get(0).a().get(0).q().get(i2).C());
                            n2Var.f6910w.startActivity(intent3);
                            break;
                        }
                    } else {
                        n2Var.E = it.next().getName();
                    }
                }
                break;
            case 2:
                l8.n0 n0Var = (l8.n0) this.f6972c;
                EpisodeDetailsActivity episodeDetailsActivity = n0Var.f69359b;
                int Y1 = episodeDetailsActivity.f58261j.b().Y1();
                ArrayList arrayList = (ArrayList) this.f6973d;
                LatestEpisodes latestEpisodes2 = (LatestEpisodes) this.f;
                if (Y1 != 1) {
                    episodeDetailsActivity.K(latestEpisodes2, ((k1.a) arrayList.get(i2)).f68415c);
                    break;
                } else {
                    Dialog dialog3 = new Dialog(episodeDetailsActivity);
                    dialog3.requestWindowFeature(1);
                    dialog3.setContentView(R.layout.dialog_bottom_stream);
                    dialog3.setCancelable(false);
                    WindowManager.LayoutParams g11 = a6.j0.g(dialog3.getWindow(), 0);
                    a6.k0.o(dialog3, g11);
                    g11.gravity = 80;
                    g11.width = -1;
                    g11.height = -1;
                    LinearLayout linearLayout9 = (LinearLayout) dialog3.findViewById(R.id.vlc);
                    LinearLayout linearLayout10 = (LinearLayout) dialog3.findViewById(R.id.mxPlayer);
                    LinearLayout linearLayout11 = (LinearLayout) dialog3.findViewById(R.id.easyplexPlayer);
                    LinearLayout linearLayout12 = (LinearLayout) dialog3.findViewById(R.id.webCast);
                    linearLayout9.setOnClickListener(new a6.t3(n0Var, arrayList, i2, latestEpisodes2, dialog3, 5));
                    linearLayout10.setOnClickListener(new a6.z0(n0Var, arrayList, i2, latestEpisodes2, dialog3, 4));
                    linearLayout12.setOnClickListener(new a6.a1(i2, 5, dialog3, n0Var, arrayList, latestEpisodes2));
                    linearLayout11.setOnClickListener(new a6.u3(n0Var, latestEpisodes2, arrayList, i2, dialog3, 6));
                    dialog3.show();
                    dialog3.getWindow().setAttributes(g11);
                    dialog3.findViewById(R.id.bt_close).setOnClickListener(new a6.n(dialog3, 6));
                    dialog3.show();
                    dialog3.getWindow().setAttributes(g11);
                    break;
                }
            case 3:
                o1.a aVar3 = ((p7.n1) this.f6972c).f73012b;
                String W = ((q7.a) p7.o1.this.f73023m.K()).W();
                p7.o1 o1Var = p7.o1.this;
                k5.a c2 = k5.a.c(W, ((q7.a) o1Var.f73023m.K()).R(), ((q7.a) o1Var.f73023m.K()).V(), ((q7.a) o1Var.f73023m.K()).S(), ((q7.a) o1Var.f73023m.K()).H(), ((k1.a) ((ArrayList) this.f6973d).get(i2)).f68415c, String.valueOf(((q7.a) o1Var.f73023m.K()).Q()), null, null, null, ((q7.a) o1Var.f73023m.K()).p(), ((q7.a) o1Var.f73023m.K()).T(), ((q7.a) o1Var.f73023m.K()).N(), null, Integer.valueOf(((q7.a) o1Var.f73023m.K()).s()), ((q7.a) o1Var.f73023m.K()).p(), ((q7.a) o1Var.f73023m.K()).b0(), ((o5.a) this.f).g(), ((q7.a) o1Var.f73023m.K()).t(), ((q7.a) o1Var.f73023m.K()).O(), ((q7.a) o1Var.f73023m.K()).f73639n0.get(), ((q7.a) o1Var.f73023m.K()).f73641o0.get(), ((q7.a) o1Var.f73023m.K()).P(), ((q7.a) o1Var.f73023m.K()).U(), ((q7.a) o1Var.f73023m.K()).f73642p.get(), ((q7.a) o1Var.f73023m.K()).L(), ((q7.a) o1Var.f73023m.K()).I(), ((q7.a) o1Var.f73023m.K()).f73627g.get());
                o1Var.f73021j = c2;
                o1Var.f73023m.e0(c2);
                ((EasyPlexMainPlayer) o1Var.k).b0();
                break;
            default:
                qa.j this$0 = (qa.j) this.f6972c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                qa.a inAppMessage = (qa.a) this.f6973d;
                Intrinsics.checkNotNullParameter(inAppMessage, "$inAppMessage");
                List prompts = (List) this.f;
                Intrinsics.checkNotNullParameter(prompts, "$prompts");
                f9.f.d(new qa.s(this$0, inAppMessage, prompts, null));
                break;
        }
    }
}
