package j7;

import a6.b3;
import a6.j0;
import a6.k0;
import a6.w;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import b7.r;
import b7.u0;
import com.movieblast.R;
import com.movieblast.data.local.entity.Download;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.genres.Genre;
import com.movieblast.ui.downloadmanager.ui.adddownload.AddInitParams;
import java.util.ArrayList;
import java.util.Iterator;
import r5.m;
import s5.o2;
import t6.i;
import t8.u;

/* loaded from: classes4.dex */
public final class h extends RecyclerView.Adapter<a> {

    /* renamed from: i, reason: collision with root package name */
    public final sm.a f67990i = new sm.a();

    /* renamed from: j, reason: collision with root package name */
    public i f67991j;
    public ArrayList k;

    /* renamed from: l, reason: collision with root package name */
    public Download f67992l;

    /* renamed from: m, reason: collision with root package name */
    public m f67993m;
    public Context n;

    /* renamed from: o, reason: collision with root package name */
    public String f67994o;

    /* renamed from: p, reason: collision with root package name */
    public Media f67995p;

    /* renamed from: q, reason: collision with root package name */
    public h7.e f67996q;

    /* renamed from: r, reason: collision with root package name */
    public i1.b f67997r;

    public class a extends RecyclerView.ViewHolder {

        /* renamed from: b, reason: collision with root package name */
        public final o2 f67998b;

        public a(@NonNull o2 o2Var) {
            super(o2Var.getRoot());
            this.f67998b = o2Var;
        }

        public static void b(final a aVar, o5.a aVar2, final String str) {
            aVar.getClass();
            final Dialog dialog = new Dialog(h.this.n);
            WindowManager.LayoutParams g2 = j0.g(b3.d(dialog, 1, R.layout.dialog_download_options, false), 0);
            k0.o(dialog, g2);
            g2.gravity = 80;
            g2.width = -1;
            g2.height = -1;
            LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.withAdm);
            LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.withApp);
            LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.with1DM);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: j7.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    h hVar = h.this;
                    u.g(hVar.n, str, hVar.f67995p, hVar.f67996q, null, false);
                    dialog.dismiss();
                }
            });
            linearLayout3.setOnClickListener(new a6.u(aVar, str, 2, dialog));
            linearLayout2.setOnClickListener(new c7.i(aVar, aVar2, str, dialog, 2));
            dialog.show();
            dialog.getWindow().setAttributes(g2);
            dialog.findViewById(R.id.bt_close).setOnClickListener(new w(dialog, 3));
            dialog.show();
            dialog.getWindow().setAttributes(g2);
        }

        public final void c(o5.a aVar, String str) {
            Iterator<Genre> it = h.this.f67995p.G().iterator();
            while (it.hasNext()) {
                h.this.f67994o = it.next().getName();
            }
            FragmentManager supportFragmentManager = ((FragmentActivity) h.this.n).getSupportFragmentManager();
            h.this.f67991j = (i) supportFragmentManager.findFragmentByTag("add_download_dialog");
            h hVar = h.this;
            if (hVar.f67991j == null) {
                Intent intent = ((FragmentActivity) hVar.n).getIntent();
                AddInitParams addInitParams = intent != null ? (AddInitParams) intent.getParcelableExtra("init_params") : null;
                if (addInitParams == null) {
                    addInitParams = new AddInitParams();
                }
                h hVar2 = h.this;
                i6.d c2 = g6.d.c(hVar2.n);
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(hVar2.n);
                if (addInitParams.f57707b == null) {
                    addInitParams.f57707b = str;
                }
                if (aVar.n() == null || aVar.n().isEmpty()) {
                    addInitParams.f = t8.c.f78943d;
                } else if (addInitParams.f == null) {
                    addInitParams.f = aVar.n();
                }
                if (aVar.f() != null && !aVar.f().isEmpty() && addInitParams.f57710g == null) {
                    addInitParams.f57710g = aVar.f();
                }
                if (addInitParams.f57711i == null) {
                    addInitParams.f57711i = "0";
                }
                if (addInitParams.f57712j == null) {
                    addInitParams.f57712j = hVar2.f67995p.getId();
                }
                if (addInitParams.f57708c == null) {
                    addInitParams.f57708c = hVar2.f67995p.p0().replaceAll("[^a-zA-Z0-9_-]", "");
                }
                if (addInitParams.k == null) {
                    addInitParams.k = hVar2.f67995p.p0();
                }
                if (addInitParams.f57713l == null) {
                    addInitParams.f57713l = hVar2.f67995p.q();
                }
                if (addInitParams.h == null) {
                    addInitParams.h = Uri.parse(c2.e());
                }
                if (addInitParams.n == null) {
                    addInitParams.n = Boolean.valueOf(defaultSharedPreferences.getBoolean(hVar2.n.getString(R.string.add_download_retry_flag), true));
                }
                if (addInitParams.f57715o == null) {
                    addInitParams.f57715o = Boolean.valueOf(defaultSharedPreferences.getBoolean(hVar2.n.getString(R.string.add_download_replace_file_flag), false));
                }
                if (addInitParams.f57714m == null) {
                    addInitParams.f57714m = Boolean.valueOf(defaultSharedPreferences.getBoolean(hVar2.n.getString(R.string.add_download_unmetered_only_flag), false));
                }
                if (hVar2.f67996q.b().f1() != null && android.support.v4.media.session.i.s(hVar2.f67996q, "threads")) {
                    addInitParams.f57716p = Integer.valueOf(Integer.parseInt(hVar2.f67996q.b().E()));
                } else if (!android.support.v4.media.session.i.s(hVar2.f67996q, "jio")) {
                    addInitParams.f57716p = 1;
                } else if (x5.e.f80623b && x5.e.f80622a) {
                    addInitParams.f57716p = Integer.valueOf(Integer.parseInt(hVar2.f67996q.b().E()));
                } else {
                    addInitParams.f57716p = 1;
                }
                h.this.f67991j = i.n(addInitParams);
                h.this.f67991j.show(supportFragmentManager, "add_download_dialog");
            }
            h hVar3 = h.this;
            hVar3.f67992l = new Download(hVar3.f67995p.getId(), h.this.f67995p.getId(), h.this.f67995p.q(), h.this.f67995p.p0(), "");
            h hVar4 = h.this;
            Download download = hVar4.f67992l;
            download.f57399q0 = "0";
            download.K1(hVar4.f67995p.C0());
            h hVar5 = h.this;
            hVar5.f67992l.Z0(hVar5.f67995p.H());
            h hVar6 = h.this;
            hVar6.f67992l.v1(hVar6.f67995p.i0());
            h hVar7 = h.this;
            hVar7.f67992l.f57403u0 = hVar7.f67995p.K();
            h.this.f67992l.b1(aVar.g());
            h hVar8 = h.this;
            Download download2 = hVar8.f67992l;
            download2.f57396n0 = hVar8.f67994o;
            download2.m1(hVar8.f67995p.S());
            j0.q(new ym.a(new r(this, 12)), jn.a.f68260b, h.this.f67990i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.k;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull a aVar, int i2) {
        a aVar2 = aVar;
        o5.a aVar3 = (o5.a) h.this.k.get(i2);
        o2 o2Var = aVar2.f67998b;
        o2Var.f75246c.setText(aVar3.l());
        o2Var.f75245b.setOnClickListener(new u0(3, aVar2, aVar3));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        int i10 = o2.f75244d;
        return new a((o2) ViewDataBinding.inflateInternal(from, R.layout.item_download, viewGroup, false, DataBindingUtil.getDefaultComponent()));
    }
}
