package c7;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import c7.n2;
import com.google.android.gms.cast.framework.CastSession;
import com.movieblast.data.local.entity.Media;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import java.util.ArrayList;
import p7.r2;

/* loaded from: classes4.dex */
public final /* synthetic */ class p1 implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7023b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7024c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7025d;
    public final /* synthetic */ Object f;

    public /* synthetic */ p1(Object obj, Object obj2, int i2, Object obj3) {
        this.f7023b = i2;
        this.f7024c = obj;
        this.f7025d = obj2;
        this.f = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f7023b) {
            case 0:
                n2.a aVar = (n2.a) this.f7024c;
                aVar.getClass();
                Media media = (Media) this.f7025d;
                if (media.y0().get(i2).f() != null && !media.y0().get(i2).f().isEmpty()) {
                    t8.c.f78949o = media.y0().get(i2).f();
                }
                if (media.y0().get(i2).n() != null && !media.y0().get(i2).n().isEmpty()) {
                    t8.c.f78950p = media.y0().get(i2).n();
                }
                if (media.y0().get(i2).d() != 1) {
                    CastSession castSession = (CastSession) this.f;
                    if (castSession != null && castSession.c()) {
                        aVar.p(media, media.y0().get(i2).i());
                        break;
                    } else {
                        n2 n2Var = n2.this;
                        if (n2Var.f6908u.b().Y1() != 1) {
                            t8.u.R((FragmentActivity) n2Var.f6910w, media, media.y0().get(i2).i(), media.y0().get(i2));
                            break;
                        } else {
                            aVar.startStreamFromExternalLaunchers(media, media.y0().get(i2).i(), media.y0().get(i2).g(), media.y0().get(i2));
                            break;
                        }
                    }
                } else {
                    aVar.r(media.y0().get(i2).i());
                    break;
                }
            default:
                r2.a aVar2 = ((p7.q2) this.f7024c).f73086b;
                String W = ((q7.a) p7.r2.this.f73111m.K()).W();
                p7.r2 r2Var = p7.r2.this;
                String S = ((q7.a) r2Var.f73111m.K()).S();
                String V = ((q7.a) r2Var.f73111m.K()).V();
                String valueOf = String.valueOf(((q7.a) r2Var.f73111m.K()).Q());
                String H = ((q7.a) r2Var.f73111m.K()).H();
                String str = ((k1.a) ((ArrayList) this.f7025d).get(i2)).f68415c;
                o5.a aVar3 = (o5.a) this.f;
                k5.a c2 = k5.a.c(W, null, V, S, H, str, valueOf, null, null, null, null, null, null, null, null, null, null, aVar3.g(), null, null, 0, 0, null, null, 0.0f, aVar3.c(), aVar3.b(), aVar3.a());
                r2Var.f73109j = c2;
                r2Var.f73111m.e0(c2);
                ((EasyPlexMainPlayer) r2Var.k).b0();
                break;
        }
    }
}
