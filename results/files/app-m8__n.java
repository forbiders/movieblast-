package m8;

import a6.i0;
import a6.n0;
import a6.w0;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import com.amazon.device.ads.DtbConstants;
import com.movieblast.R;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.genres.Genre;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.ui.settings.SettingsActivity;
import com.movieblast.util.NativeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import p7.q1;
import p7.y1;

/* loaded from: classes7.dex */
public final /* synthetic */ class n implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f70116b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f70117c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f70118d;

    public /* synthetic */ n(int i2, Object obj, Object obj2) {
        this.f70116b = i2;
        this.f70117c = obj;
        this.f70118d = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        String checkSecureEnvi;
        Object obj = this.f70118d;
        Object obj2 = this.f70117c;
        switch (this.f70116b) {
            case 0:
                SettingsActivity settingsActivity = (SettingsActivity) obj2;
                settingsActivity.f58306l.putString("player_aspect_ratio", (String) ((ArrayList) obj).get(i2)).apply();
                settingsActivity.f58307m.getString("player_aspect_ratio", "default");
                settingsActivity.f58302d.f74934u.setText(String.format(settingsActivity.getString(R.string.current_aspect_ratio), settingsActivity.f58307m.getString("player_aspect_ratio", "default")));
                dialogInterface.dismiss();
                break;
            default:
                y1 y1Var = (y1) obj2;
                y1Var.getClass();
                Media media = (Media) obj;
                if (media.h0().get(0).a().get(0).q().get(i2).y() != null && !media.h0().get(0).a().get(0).q().get(i2).y().isEmpty()) {
                    t8.c.f78949o = media.h0().get(0).a().get(0).q().get(i2).y();
                }
                if (media.h0().get(0).a().get(0).q().get(i2).G() != null && !media.h0().get(0).a().get(0).q().get(i2).G().isEmpty()) {
                    t8.c.f78950p = media.h0().get(0).a().get(0).q().get(i2).G();
                }
                String valueOf = String.valueOf(media.h0().get(0).b());
                Integer j10 = i0.j(media.h0().get(0).a().get(0));
                String k = media.h0().get(0).a().get(0).k();
                String valueOf2 = String.valueOf(media.h0().get(0).a().get(0).i());
                String d10 = media.h0().get(0).d();
                String d11 = media.h0().get(0).d();
                String valueOf3 = String.valueOf(media.h0().get(0).a().get(0).i());
                String o3 = media.h0().get(0).a().get(0).o();
                float parseFloat = Float.parseFloat(media.h0().get(0).a().get(i2).r());
                String D = media.h0().get(0).a().get(0).q().get(i2).D();
                StringBuilder q2 = w0.q("S0", d10, ExifInterface.LONGITUDE_EAST);
                q2.append(media.h0().get(0).a().get(0).e());
                q2.append(" : ");
                q2.append(media.h0().get(0).a().get(0).k());
                String sb2 = q2.toString();
                String C = media.h0().get(0).a().get(0).q().get(i2).C();
                String U = media.U();
                Integer g2 = media.h0().get(0).a().get(0).g();
                Integer n = media.h0().get(0).a().get(0).n();
                int z2 = media.h0().get(0).a().get(0).q().get(i2).z();
                int q10 = media.h0().get(0).a().get(0).q().get(i2).q();
                String s10 = media.h0().get(0).a().get(0).q().get(i2).s();
                String r3 = media.h0().get(0).a().get(0).q().get(i2).r();
                Iterator<Genre> it = media.G().iterator();
                while (it.hasNext()) {
                    y1Var.f73199q = it.next().getName();
                }
                int u2 = media.h0().get(0).a().get(0).q().get(i2).u();
                Context context = y1Var.n;
                if (u2 != 1) {
                    int F = media.h0().get(0).a().get(0).q().get(i2).F();
                    h7.e eVar = y1Var.f73196m;
                    if (F != 1) {
                        if (C.startsWith(ProxyConfig.MATCH_HTTP)) {
                            checkSecureEnvi = C;
                        } else {
                            String concat = DtbConstants.HTTPS.concat(C);
                            checkSecureEnvi = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                        }
                        if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
                            a7.i.p(checkSecureEnvi);
                        }
                        k5.a c2 = k5.a.c(media.getId(), null, D, "1", sb2, checkSecureEnvi, o3, null, j10, d10, valueOf3, valueOf, k, d11, null, valueOf2, Integer.valueOf(media.V()), z2, media.K(), U, g2.intValue(), n.intValue(), y1Var.f73199q, media.getName(), parseFloat, s10, r3, q10);
                        y1Var.getClass();
                        ((EasyPlexMainPlayer) context).d0(c2);
                        break;
                    } else {
                        y1Var.f73200r = new i1.b(context);
                        if (eVar.b().N0() != null && !m4.b.b(eVar)) {
                            i1.b.e = n0.h(eVar, y1Var.f73200r);
                        }
                        i1.b bVar = y1Var.f73200r;
                        String str = t8.c.k;
                        bVar.getClass();
                        i1.b.f66269d = str;
                        i1.b bVar2 = y1Var.f73200r;
                        bVar2.f66272b = new q1(y1Var, media, D, sb2, o3, j10, d10, valueOf3, valueOf, k, d11, valueOf2, z2, U, g2, n, parseFloat, s10, r3, q10);
                        bVar2.b(C);
                        break;
                    }
                } else {
                    Intent intent = new Intent(context, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", C);
                    context.startActivity(intent);
                    break;
                }
                break;
        }
    }
}
