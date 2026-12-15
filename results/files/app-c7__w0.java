package c7;

import android.content.DialogInterface;
import android.content.Intent;
import androidx.webkit.ProxyConfig;
import c7.i0;
import com.amazon.device.ads.DtbConstants;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.PlaybackParameters;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.episode.LatestEpisodes;
import com.movieblast.ui.player.activities.EasyPlexPlayerActivity;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p7.c1;

/* loaded from: classes4.dex */
public final /* synthetic */ class w0 implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7172b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7173c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7174d;
    public final /* synthetic */ Object f;

    public /* synthetic */ w0(Object obj, Object obj2, int i2, Object obj3) {
        this.f7172b = i2;
        this.f7173c = obj;
        this.f7174d = obj2;
        this.f = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f7172b) {
            case 0:
                i0.b bVar = ((x0) this.f7173c).f7202d;
                i0 i0Var = i0.this;
                LatestEpisodes latestEpisodes = (LatestEpisodes) this.f7174d;
                i0Var.f6759r = latestEpisodes.D();
                c5.b bVar2 = (c5.b) this.f;
                int u2 = bVar2.e().get(0).q().get(i2).u();
                i0 i0Var2 = i0.this;
                if (u2 != 1) {
                    if (bVar2.e().get(0).q().get(i2).F() != 1) {
                        String C = bVar2.e().get(0).q().get(i2).C();
                        if (!C.startsWith(ProxyConfig.MATCH_HTTP)) {
                            String concat = DtbConstants.HTTPS.concat(C);
                            C = (i0Var2.f6756o.b().f1() == null || !android.support.v4.media.session.i.s(i0Var2.f6756o, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                        }
                        if (i0Var2.f6756o.b().f1() != null && android.support.v4.media.session.i.s(i0Var2.f6756o, "linkcheck")) {
                            a7.i.p(C);
                        }
                        i0.b.b(bVar, latestEpisodes, C);
                        break;
                    } else {
                        i0.b.e(bVar, latestEpisodes);
                        break;
                    }
                } else {
                    Intent intent = new Intent(i0Var2.f6753j, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", bVar2.e().get(0).q().get(i2).C());
                    i0Var2.f6753j.startActivity(intent);
                    break;
                }
            case 1:
                g8.b bVar3 = (g8.b) this.f7173c;
                WeakReference<ExoPlayer> weakReference = bVar3.f65298a;
                ExoPlayer exoPlayer = weakReference != null ? weakReference.get() : null;
                WeakReference<EasyPlexPlayerActivity> weakReference2 = bVar3.f65299b;
                EasyPlexPlayerActivity easyPlexPlayerActivity = weakReference2 != null ? weakReference2.get() : null;
                if (exoPlayer != null && easyPlexPlayerActivity != null && !easyPlexPlayerActivity.isFinishing()) {
                    exoPlayer.b(new PlaybackParameters(((Float) ((ArrayList) this.f7174d).get(i2)).floatValue(), exoPlayer.getPlaybackParameters().f29149c));
                    ((q7.a) easyPlexPlayerActivity.K()).n.set(a6.k0.k(new StringBuilder("Speed ("), (String) ((ArrayList) this.f).get(i2), ")"));
                    dialogInterface.dismiss();
                    break;
                } else {
                    dialogInterface.dismiss();
                    break;
                }
            default:
                c1.b bVar4 = (c1.b) this.f7173c;
                bVar4.getClass();
                p7.c1.this.e((Media) this.f7174d, ((k1.a) ((ArrayList) this.f).get(i2)).f68415c);
                break;
        }
    }
}
