package com.movieblast.ui.streaming;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.cast.framework.CastSession;
import com.movieblast.R;
import com.movieblast.data.local.entity.Media;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import o7.e0;
import t8.e;

/* loaded from: classes7.dex */
public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f58428b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f58429c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f58430d;

    public /* synthetic */ m(int i2, Object obj, Object obj2) {
        this.f58428b = i2;
        this.f58429c = obj;
        this.f58430d = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, final int i2) {
        Object obj = this.f58430d;
        Object obj2 = this.f58429c;
        switch (this.f58428b) {
            case 0:
                int i10 = StreamingetailsActivity.G;
                StreamingetailsActivity streamingetailsActivity = (StreamingetailsActivity) obj2;
                streamingetailsActivity.getClass();
                Media media = (Media) obj;
                if (media.y0().get(i2).f() != null && !media.y0().get(i2).f().isEmpty()) {
                    t8.c.f78949o = media.y0().get(i2).f();
                }
                if (media.y0().get(i2).n() != null && !media.y0().get(i2).n().isEmpty()) {
                    t8.c.f78950p = media.y0().get(i2).n();
                }
                if (media.y0().get(i2).d() != 1) {
                    CastSession castSession = streamingetailsActivity.B;
                    if (castSession != null && castSession.c()) {
                        streamingetailsActivity.M(media, media.y0().get(i2).i());
                        break;
                    } else if (streamingetailsActivity.n.b().Y1() != 1) {
                        streamingetailsActivity.N(media, media.y0().get(i2).i(), media.y0().get(i2));
                        break;
                    } else {
                        streamingetailsActivity.P(media, media.y0().get(i2).i(), media.y0().get(i2));
                        break;
                    }
                } else {
                    String i11 = media.y0().get(i2).i();
                    Intent intent = new Intent(streamingetailsActivity, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", i11);
                    streamingetailsActivity.startActivity(intent);
                    break;
                }
                break;
            default:
                final e0 e0Var = (e0) obj2;
                e0Var.getClass();
                StringBuilder sb2 = new StringBuilder();
                String absolutePath = Environment.getDataDirectory().getAbsolutePath();
                EasyPlexMainPlayer easyPlexMainPlayer = e0Var.f71017b;
                sb2.append(easyPlexMainPlayer.getExternalFilesDir(absolutePath));
                sb2.append("/subs.zip");
                List list = (List) obj;
                final ArrayList arrayList = (ArrayList) list;
                new t8.e(sb2.toString(), new e.a() { // from class: o7.b0
                    @Override // t8.e.a
                    public final void b(File file) {
                        e0 e0Var2 = e0.this;
                        e0Var2.getClass();
                        Log.f();
                        ur.a aVar = new ur.a("subs.zip");
                        StringBuilder sb3 = new StringBuilder();
                        String absolutePath2 = Environment.getDataDirectory().getAbsolutePath();
                        EasyPlexMainPlayer easyPlexMainPlayer2 = e0Var2.f71017b;
                        sb3.append(easyPlexMainPlayer2.getExternalFilesDir(absolutePath2));
                        sb3.append("/subs.zip");
                        bs.f h = aVar.h(sb3.toString());
                        if (h != null) {
                            aVar.t(h);
                            return;
                        }
                        List list2 = arrayList;
                        int i12 = i2;
                        if ("srt".equals(((p5.d) list2.get(i12)).e())) {
                            new ur.a(file).d(((p5.d) list2.get(i12)).d(), String.valueOf(easyPlexMainPlayer2.getExternalFilesDir(Environment.getDataDirectory().getAbsolutePath())), "1.srt");
                            Log.f();
                        } else if ("vtt".equals(((p5.d) list2.get(i12)).e())) {
                            new ur.a(file).d(((p5.d) list2.get(i12)).d(), String.valueOf(easyPlexMainPlayer2.getExternalFilesDir(Environment.getDataDirectory().getAbsolutePath())), "1.vtt");
                            Log.f();
                        } else if ("ssa".equals(((p5.d) list2.get(i12)).e())) {
                            new ur.a(file).d(((p5.d) list2.get(i12)).d(), String.valueOf(easyPlexMainPlayer2.getExternalFilesDir(Environment.getDataDirectory().getAbsolutePath())), "1.ssa");
                            Log.f();
                        }
                    }
                }).execute(((p5.d) list.get(i2)).g());
                Toast.makeText(easyPlexMainPlayer, "The " + ((p5.d) list.get(i2)).a() + easyPlexMainPlayer.getString(R.string.ready_5sec), 1).show();
                EasyPlexMainPlayer easyPlexMainPlayer2 = easyPlexMainPlayer.f58100i0;
                if (easyPlexMainPlayer2 != null) {
                    easyPlexMainPlayer2.c0();
                }
                if ("srt".equals(((p5.d) list.get(i2)).e())) {
                    final ArrayList arrayList2 = (ArrayList) list;
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: o7.c0
                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb3 = new StringBuilder("file:///storage/emulated/0/Android/data/");
                            EasyPlexMainPlayer easyPlexMainPlayer3 = e0.this.f71017b;
                            sb3.append(easyPlexMainPlayer3.getPackageName());
                            sb3.append("/files/data/1.srt");
                            String sb4 = sb3.toString();
                            String a10 = ((p5.d) arrayList2.get(i2)).a();
                            String W = ((q7.a) easyPlexMainPlayer3.K()).W();
                            String S = ((q7.a) easyPlexMainPlayer3.K()).S();
                            k5.a c2 = k5.a.c(W, a10, ((q7.a) easyPlexMainPlayer3.K()).V(), S, ((q7.a) easyPlexMainPlayer3.K()).H(), String.valueOf(((q7.a) easyPlexMainPlayer3.K()).X()), String.valueOf(((q7.a) easyPlexMainPlayer3.K()).Q()), String.valueOf(t8.u.d(easyPlexMainPlayer3, Uri.parse(sb4))), null, null, null, null, null, null, null, null, null, ((q7.a) easyPlexMainPlayer3.K()).f73632j.get(), ((q7.a) easyPlexMainPlayer3.K()).t(), ((q7.a) easyPlexMainPlayer3.K()).O(), ((q7.a) easyPlexMainPlayer3.K()).f73639n0.get(), ((q7.a) easyPlexMainPlayer3.K()).f73641o0.get(), ((q7.a) easyPlexMainPlayer3.K()).P(), null, 0.0f, ((q7.a) easyPlexMainPlayer3.K()).L(), ((q7.a) easyPlexMainPlayer3.K()).I(), ((q7.a) easyPlexMainPlayer3.K()).f73627g.get());
                            easyPlexMainPlayer3.E = c2;
                            easyPlexMainPlayer3.e0(c2);
                            ((q7.a) easyPlexMainPlayer3.K()).c0();
                            ((q7.a) easyPlexMainPlayer3.K()).j0(a10);
                        }
                    }, 5000L);
                } else if ("vtt".equals(((p5.d) list.get(i2)).e())) {
                    final ArrayList arrayList3 = (ArrayList) list;
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: o7.d0
                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb3 = new StringBuilder("file:///storage/emulated/0/Android/data/");
                            EasyPlexMainPlayer easyPlexMainPlayer3 = e0.this.f71017b;
                            sb3.append(easyPlexMainPlayer3.getPackageName());
                            sb3.append("/files/data/1.vtt");
                            String sb4 = sb3.toString();
                            String a10 = ((p5.d) arrayList3.get(i2)).a();
                            String W = ((q7.a) easyPlexMainPlayer3.K()).W();
                            String S = ((q7.a) easyPlexMainPlayer3.K()).S();
                            k5.a c2 = k5.a.c(W, a10, ((q7.a) easyPlexMainPlayer3.K()).V(), S, ((q7.a) easyPlexMainPlayer3.K()).H(), String.valueOf(((q7.a) easyPlexMainPlayer3.K()).X()), String.valueOf(((q7.a) easyPlexMainPlayer3.K()).Q()), String.valueOf(t8.u.d(easyPlexMainPlayer3, Uri.parse(sb4))), null, null, null, null, null, null, null, null, null, ((q7.a) easyPlexMainPlayer3.K()).f73632j.get(), ((q7.a) easyPlexMainPlayer3.K()).t(), ((q7.a) easyPlexMainPlayer3.K()).O(), ((q7.a) easyPlexMainPlayer3.K()).f73639n0.get(), ((q7.a) easyPlexMainPlayer3.K()).f73641o0.get(), ((q7.a) easyPlexMainPlayer3.K()).P(), null, 0.0f, ((q7.a) easyPlexMainPlayer3.K()).L(), ((q7.a) easyPlexMainPlayer3.K()).I(), ((q7.a) easyPlexMainPlayer3.K()).f73627g.get());
                            easyPlexMainPlayer3.E = c2;
                            easyPlexMainPlayer3.e0(c2);
                            ((q7.a) easyPlexMainPlayer3.K()).c0();
                            ((q7.a) easyPlexMainPlayer3.K()).j0(a10);
                        }
                    }, 5000L);
                } else if ("ssa".equals(((p5.d) list.get(i2)).e())) {
                    new Handler(Looper.getMainLooper()).postDelayed(new androidx.profileinstaller.a(i2, e0Var, 2, (ArrayList) list), 5000L);
                }
                dialogInterface.dismiss();
                break;
        }
    }
}
