package b7;

import a6.b3;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import androidx.webkit.ProxyConfig;
import c7.n2;
import c7.w3;
import com.amazon.device.ads.DtbConstants;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.inmobi.media.Mk;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.movieblast.R;
import com.movieblast.data.model.certifications.Certification;
import com.movieblast.data.model.featureds.Featured;
import com.movieblast.ui.downloadmanager.core.model.data.entity.UserAgent;
import com.movieblast.ui.downloadmanager.ui.browser.bookmarks.BrowserBookmarkItem;
import com.movieblast.ui.downloadmanager.ui.browser.bookmarks.a;
import com.movieblast.ui.home.HomeFragment;
import com.movieblast.ui.moviedetails.MovieDetailsActivity;
import com.movieblast.util.NativeUtils;
import j7.h;
import t6.s;

/* loaded from: classes4.dex */
public final /* synthetic */ class u0 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5930b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5931c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5932d;

    public /* synthetic */ u0(int i2, Object obj, Object obj2) {
        this.f5930b = i2;
        this.f5931c = obj;
        this.f5932d = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String property;
        int i2 = 2;
        int i10 = 1;
        int i11 = 0;
        Object obj = this.f5932d;
        Object obj2 = this.f5931c;
        switch (this.f5930b) {
            case 0:
                PagedList.Config config = HomeFragment.f57812z0;
                HomeFragment homeFragment = (HomeFragment) obj2;
                homeFragment.getClass();
                ym.b bVar = new ym.b(new ym.a(new r(homeFragment, i11)).d(jn.a.f68260b), qm.b.a());
                xm.c cVar = new xm.c(new a6.i0(10), new androidx.fragment.app.k(homeFragment, i2));
                bVar.b(cVar);
                homeFragment.f57852w0.b(cVar);
                homeFragment.s();
                ((Dialog) obj).dismiss();
                break;
            case 1:
                n2.a aVar = (n2.a) obj2;
                a6.m0.f(n2.this.A.a(String.valueOf(((Featured) obj).s())).f(jn.a.f68260b)).b(new w3(aVar));
                break;
            case 2:
                int i12 = MovieDetailsActivity.O;
                MovieDetailsActivity movieDetailsActivity = (MovieDetailsActivity) obj2;
                movieDetailsActivity.getClass();
                String r3 = ((Certification) obj).r();
                ConstraintLayout constraintLayout = movieDetailsActivity.h.f75047p;
                MutableLiveData<String> mutableLiveData = t8.u.f78984a;
                Snackbar i13 = Snackbar.i(constraintLayout, "", 0);
                View inflate = movieDetailsActivity.getLayoutInflater().inflate(R.layout.snackbar_login, (ViewGroup) null);
                BaseTransientBottomBar.SnackbarBaseLayout snackbarBaseLayout = i13.f38097i;
                snackbarBaseLayout.setBackgroundColor(0);
                Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) snackbarBaseLayout;
                snackbarLayout.setPadding(0, 0, 0, 0);
                ((TextView) inflate.findViewById(R.id.meaning)).setText(r3);
                snackbarLayout.addView(inflate, 0);
                i13.k();
                break;
            case 3:
                h.a aVar2 = (h.a) obj2;
                j7.h hVar = j7.h.this;
                o5.a aVar3 = (o5.a) obj;
                if (hVar.f67996q.b().t() != 1) {
                    if (aVar3.e() != 1) {
                        if (aVar3.m() != 1) {
                            String i14 = aVar3.i();
                            if (!i14.startsWith(ProxyConfig.MATCH_HTTP)) {
                                String concat = DtbConstants.HTTPS.concat(i14);
                                i14 = (hVar.f67996q.b().f1() == null || !android.support.v4.media.session.i.s(hVar.f67996q, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                            }
                            if (hVar.f67996q.b().f1() != null && android.support.v4.media.session.i.s(hVar.f67996q, "linkcheck")) {
                                a7.i.p(i14);
                            }
                            aVar2.c(aVar3, i14);
                            break;
                        } else {
                            hVar.f67997r = new i1.b(hVar.n);
                            if (hVar.f67996q.b().N0() != null && !m4.b.b(hVar.f67996q)) {
                                i1.b.e = a6.n0.h(hVar.f67996q, hVar.f67997r);
                            }
                            i1.b bVar2 = hVar.f67997r;
                            String str = t8.c.k;
                            bVar2.getClass();
                            i1.b.f66269d = str;
                            i1.b bVar3 = hVar.f67997r;
                            bVar3.f66272b = new j7.g(aVar2, aVar3);
                            bVar3.b(aVar3.i());
                            break;
                        }
                    } else {
                        hVar.n.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(aVar3.i())));
                        break;
                    }
                } else if (aVar3.e() != 1) {
                    if (aVar3.m() != 1) {
                        String i15 = aVar3.i();
                        if (!i15.startsWith(ProxyConfig.MATCH_HTTP)) {
                            String concat2 = DtbConstants.HTTPS.concat(i15);
                            i15 = (hVar.f67996q.b().f1() == null || !android.support.v4.media.session.i.s(hVar.f67996q, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                        }
                        String str2 = i15;
                        if (hVar.f67996q.b().f1() != null && android.support.v4.media.session.i.s(hVar.f67996q, "linkcheck")) {
                            a7.i.p(str2);
                        }
                        Dialog dialog = new Dialog(hVar.n);
                        WindowManager.LayoutParams g2 = a6.j0.g(b3.d(dialog, 1, R.layout.dialog_download_options, false), 0);
                        a6.k0.o(dialog, g2);
                        g2.gravity = 80;
                        g2.width = -1;
                        g2.height = -1;
                        LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.withAdm);
                        LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.withApp);
                        LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.with1DM);
                        linearLayout.setOnClickListener(new c7.h1(3, aVar2, str2));
                        linearLayout3.setOnClickListener(new f7.e(i10, aVar2, str2));
                        linearLayout2.setOnClickListener(new a6.f0(aVar2, aVar3, str2, dialog, 5));
                        dialog.show();
                        dialog.getWindow().setAttributes(g2);
                        dialog.findViewById(R.id.bt_close).setOnClickListener(new n0(dialog, i2));
                        dialog.show();
                        dialog.getWindow().setAttributes(g2);
                        break;
                    } else {
                        hVar.f67997r = new i1.b(hVar.n);
                        if (hVar.f67996q.b().N0() != null && !m4.b.b(hVar.f67996q)) {
                            i1.b.e = a6.n0.h(hVar.f67996q, hVar.f67997r);
                        }
                        i1.b bVar4 = hVar.f67997r;
                        String str3 = t8.c.k;
                        bVar4.getClass();
                        i1.b.f66269d = str3;
                        i1.b bVar5 = hVar.f67997r;
                        bVar5.f66272b = new j7.e(aVar2, aVar3);
                        bVar5.b(aVar3.i());
                        break;
                    }
                } else {
                    hVar.n.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(aVar3.i())));
                    break;
                }
                break;
            case 4:
                Mk.a((Mk) obj2, (Image) obj, view);
                break;
            case 5:
                s.a aVar4 = ((t6.s) obj2).f78918b;
                if (aVar4 != null) {
                    t6.i iVar = ((t6.b) aVar4).f78853b;
                    final t6.q qVar = iVar.f;
                    qVar.getClass();
                    final UserAgent userAgent = (UserAgent) obj;
                    String str4 = userAgent.userAgent;
                    t6.o oVar = qVar.e;
                    if (str4.equals(oVar.f78888p)) {
                        n6.o oVar2 = (n6.o) qVar.f78904i;
                        oVar2.getClass();
                        try {
                            property = WebSettings.getDefaultUserAgent(oVar2.f70597a);
                        } catch (UnsupportedOperationException unused) {
                            property = System.getProperty("http.agent");
                        }
                        if (property == null) {
                            property = qVar.f78901c.h();
                        }
                        oVar.f78888p = property;
                    }
                    fm.e o3 = new fm.a(new am.a() { // from class: t6.p
                        @Override // am.a
                        public final void run() {
                            q.this.f78900b.f68448b.e().c(userAgent);
                        }
                    }).o(ln.a.f69653c);
                    em.g gVar = new em.g();
                    o3.m(gVar);
                    iVar.f78865j.c(gVar);
                    break;
                }
                break;
            default:
                PopupMenu popupMenu = new PopupMenu(view.getContext(), view);
                popupMenu.inflate(R.menu.browser_bookmark_popup);
                popupMenu.setOnMenuItemClickListener(new c7.b(11, (a.b) obj2, (BrowserBookmarkItem) obj));
                popupMenu.show();
                break;
        }
    }
}
