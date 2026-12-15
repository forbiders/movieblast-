package c7;

import android.content.Intent;
import androidx.appcompat.app.AlertDialog;
import androidx.webkit.ProxyConfig;
import c7.i0;
import com.amazon.device.ads.DtbConstants;
import com.movieblast.R;
import com.movieblast.data.model.episode.LatestEpisodes;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class x0 implements rm.h<c5.b> {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LatestEpisodes f7200b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7201c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0.b f7202d;

    public x0(i0.b bVar, LatestEpisodes latestEpisodes, String str) {
        this.f7202d = bVar;
        this.f7200b = latestEpisodes;
        this.f7201c = str;
    }

    @Override // rm.h
    public final void onNext(@NotNull c5.b bVar) {
        c5.b bVar2 = bVar;
        List<h5.b> q2 = bVar2.e().get(0).q();
        i0.b bVar3 = this.f7202d;
        if (q2 == null || bVar2.e().get(0).q().isEmpty()) {
            t8.d.e(i0.this.f6753j);
            return;
        }
        int A1 = i0.this.f6756o.b().A1();
        i0 i0Var = i0.this;
        LatestEpisodes latestEpisodes = this.f7200b;
        if (A1 == 1) {
            String[] strArr = new String[bVar2.e().get(0).q().size()];
            for (int i2 = 0; i2 < bVar2.e().get(0).q().size(); i2++) {
                strArr[i2] = String.valueOf(bVar2.e().get(0).q().get(i2).D());
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(i0Var.f6753j, R.style.MyAlertDialogTheme);
            builder.setTitle(R.string.source_quality);
            builder.setCancelable(true);
            builder.setItems(strArr, new w0(this, latestEpisodes, 0, bVar2));
            builder.show();
            return;
        }
        if (latestEpisodes.x().equals("1")) {
            Intent intent = new Intent(i0Var.f6753j, (Class<?>) EmbedActivity.class);
            intent.putExtra("link", this.f7201c);
            i0Var.f6753j.startActivity(intent);
        } else {
            if (latestEpisodes.T() == 1) {
                i0.b.e(bVar3, latestEpisodes);
                return;
            }
            String J = latestEpisodes.J();
            if (!J.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat = DtbConstants.HTTPS.concat(J);
                J = (i0Var.f6756o.b().f1() == null || !android.support.v4.media.session.i.s(i0Var.f6756o, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
            }
            if (i0Var.f6756o.b().f1() != null && android.support.v4.media.session.i.s(i0Var.f6756o, "linkcheck")) {
                a7.i.p(J);
            }
            i0.b.b(bVar3, latestEpisodes, J);
        }
    }

    @Override // rm.h
    public final void onComplete() {
    }

    @Override // rm.h
    public final void a(@NotNull sm.b bVar) {
    }

    @Override // rm.h
    public final void onError(@NotNull Throwable th2) {
    }
}
