package o8;

import a6.b3;
import a6.g1;
import a6.j0;
import a6.k0;
import a6.n0;
import a6.w;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.support.v4.media.session.i;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.webkit.ProxyConfig;
import c7.f2;
import c7.z1;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.cast.framework.CastSession;
import com.movieblast.R;
import com.movieblast.data.local.entity.History;
import com.movieblast.data.local.entity.Media;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.ui.trailer.TrailerPreviewActivity;
import com.movieblast.util.NativeUtils;
import h7.e;
import java.util.ArrayList;
import s8.m;
import s8.t;
import t8.c;
import x5.d;

/* loaded from: classes7.dex */
public final /* synthetic */ class b implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f71129b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f71130c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f71131d;
    public final /* synthetic */ Object f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f71132g;

    public /* synthetic */ b(TrailerPreviewActivity.b bVar, String str, ArrayList arrayList, String str2) {
        this.f71130c = bVar;
        this.f71131d = str;
        this.f71132g = arrayList;
        this.f = str2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, final int i2) {
        String checkSecureEnvi;
        switch (this.f71129b) {
            case 0:
                TrailerPreviewActivity.b bVar = (TrailerPreviewActivity.b) this.f71130c;
                bVar.getClass();
                TrailerPreviewActivity trailerPreviewActivity = TrailerPreviewActivity.this;
                Intent intent = new Intent(trailerPreviewActivity, (Class<?>) EasyPlexMainPlayer.class);
                intent.putExtra("easyplex_media_key", k5.a.c("4", null, null, "trailer", (String) this.f71131d, ((k1.a) ((ArrayList) this.f71132g).get(i2)).f68415c, (String) this.f, null, null, null, null, null, null, null, null, null, null, 0, null, null, 0, 0, null, null, 0.0f, null, null, 0));
                trailerPreviewActivity.startActivity(intent);
                trailerPreviewActivity.finish();
                break;
            default:
                final m.a.b bVar2 = (m.a.b) this.f71130c;
                bVar2.getClass();
                final Media media = (Media) this.f71131d;
                if (media.y0().get(i2).f() != null && !media.y0().get(i2).f().isEmpty()) {
                    c.f78949o = media.y0().get(i2).f();
                }
                if (media.y0().get(i2).n() != null && !media.y0().get(i2).n().isEmpty()) {
                    c.f78950p = media.y0().get(i2).n();
                }
                int d10 = media.y0().get(i2).d();
                m.a aVar = m.a.this;
                if (d10 == 1) {
                    Intent intent2 = new Intent(m.this.f75738s, (Class<?>) EmbedActivity.class);
                    intent2.putExtra("link", media.y0().get(0).i());
                    m.this.f75738s.startActivity(intent2);
                } else {
                    int m2 = media.y0().get(i2).m();
                    CastSession castSession = (CastSession) this.f;
                    final History history = (History) this.f71132g;
                    if (m2 == 1) {
                        m mVar = m.this;
                        m mVar2 = m.this;
                        mVar.n = new i1.b(mVar2.f75738s);
                        e eVar = mVar2.f75739t;
                        if (eVar.b().N0() != null && !m4.b.b(eVar)) {
                            i1.b.e = n0.h(eVar, mVar2.n);
                        }
                        i1.b bVar3 = mVar2.n;
                        String str = c.k;
                        bVar3.getClass();
                        i1.b.f66269d = str;
                        i1.b bVar4 = mVar2.n;
                        bVar4.f66272b = new t(bVar2, castSession, media, i2, history);
                        bVar4.b(media.y0().get(i2).i());
                    } else if (castSession == null || !castSession.c()) {
                        int Y1 = m.this.f75739t.b().Y1();
                        m mVar3 = m.this;
                        if (Y1 == 1) {
                            final Dialog dialog = new Dialog(mVar3.f75738s);
                            WindowManager.LayoutParams g2 = j0.g(b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
                            k0.o(dialog, g2);
                            g2.gravity = 80;
                            g2.width = -1;
                            g2.height = -1;
                            LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
                            LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
                            LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
                            LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
                            String i10 = media.y0().get(i2).i();
                            boolean startsWith = i10.startsWith(ProxyConfig.MATCH_HTTP);
                            e eVar2 = mVar3.f75739t;
                            if (startsWith) {
                                checkSecureEnvi = i10;
                            } else {
                                String concat = DtbConstants.HTTPS.concat(i10);
                                checkSecureEnvi = (eVar2.b().f1() == null || !i.s(eVar2, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : d.a(concat);
                            }
                            if (eVar2.b().f1() != null && i.s(eVar2, "linkcheck")) {
                                a7.i.p(checkSecureEnvi);
                            }
                            linearLayout.setOnClickListener(new g1(i2, 5, dialog, bVar2, checkSecureEnvi, media));
                            linearLayout2.setOnClickListener(new f2(bVar2, checkSecureEnvi, media, i2, dialog));
                            linearLayout4.setOnClickListener(new z1(bVar2, checkSecureEnvi, media, dialog, 4));
                            final String str2 = checkSecureEnvi;
                            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: s8.o
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    m.a.d(m.a.this, media, i2, history, str2);
                                    dialog.hide();
                                }
                            });
                            dialog.show();
                            dialog.getWindow().setAttributes(g2);
                            dialog.findViewById(R.id.bt_close).setOnClickListener(new w(dialog, 7));
                            dialog.show();
                            dialog.getWindow().setAttributes(g2);
                        } else {
                            String i11 = media.y0().get(i2).i();
                            if (!i11.startsWith(ProxyConfig.MATCH_HTTP)) {
                                String concat2 = DtbConstants.HTTPS.concat(i11);
                                i11 = (mVar3.f75739t.b().f1() == null || !i.s(mVar3.f75739t, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : d.a(concat2);
                            }
                            if (mVar3.f75739t.b().f1() != null && i.s(mVar3.f75739t, "linkcheck")) {
                                a7.i.p(i11);
                            }
                            m.a.d(aVar, media, i2, history, i11);
                        }
                    } else {
                        String i12 = media.y0().get(i2).i();
                        if (!i12.startsWith(ProxyConfig.MATCH_HTTP)) {
                            String concat3 = DtbConstants.HTTPS.concat(i12);
                            i12 = (m.this.f75739t.b().f1() == null || !i.s(m.this.f75739t, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : d.a(concat3);
                        }
                        m.a.b(aVar, castSession, i12, media);
                    }
                }
                dialogInterface.dismiss();
                break;
        }
    }

    public /* synthetic */ b(m.a.b bVar, Media media, CastSession castSession, History history) {
        this.f71130c = bVar;
        this.f71131d = media;
        this.f = castSession;
        this.f71132g = history;
    }
}
