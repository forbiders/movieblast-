package c7;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.mediarouter.media.MediaControlIntent;
import c7.d;
import com.mbridge.msdk.foundation.download.Command;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.episode.LatestEpisodes;
import com.movieblast.ui.moviedetails.MovieDetailsActivity;
import java.io.Serializable;
import java.util.ArrayList;
import s8.m;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6726b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Dialog f6727c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6728d;
    public final /* synthetic */ Serializable f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6729g;

    public /* synthetic */ h(Dialog dialog, Media media, MovieDetailsActivity movieDetailsActivity, String str, o5.a aVar) {
        this.f6726b = 1;
        this.f6728d = movieDetailsActivity;
        this.f = str;
        this.f6729g = media;
        this.f6727c = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Dialog dialog = this.f6727c;
        Serializable serializable = this.f;
        Object obj = this.f6729g;
        Object obj2 = this.f6728d;
        switch (this.f6726b) {
            case 0:
                d.a aVar = ((n) obj2).f6890b;
                Context context = d.this.f6590p;
                String str = ((k1.a) ((ArrayList) serializable).get(0)).f68415c;
                h7.e eVar = d.this.f6592r;
                t8.u.X(context, str, (LatestEpisodes) obj);
                dialog.hide();
                break;
            case 1:
                int i2 = MovieDetailsActivity.O;
                MovieDetailsActivity movieDetailsActivity = (MovieDetailsActivity) obj2;
                movieDetailsActivity.getClass();
                MutableLiveData<String> mutableLiveData = t8.u.f78984a;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(Uri.parse((String) serializable), "video/*");
                intent.setPackage("org.videolan.vlc");
                intent.putExtra("title", t8.u.f78990j);
                intent.putExtra("poster", ((Media) obj).q());
                Bundle bundle = new Bundle();
                bundle.putString(Command.HTTP_HEADER_USER_AGENT, t8.c.f78950p);
                bundle.putString("Referer", t8.c.f78949o);
                intent.putExtra(MediaControlIntent.EXTRA_ITEM_HTTP_HEADERS, bundle);
                intent.putExtra("headers", bundle);
                intent.putExtra("secure_uri", true);
                try {
                    movieDetailsActivity.startActivity(intent);
                } catch (ActivityNotFoundException unused) {
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setData(Uri.parse("market://details?id=org.videolan.vlc"));
                    movieDetailsActivity.startActivity(intent2);
                }
                dialog.hide();
                break;
            case 2:
                l8.k kVar = (l8.k) obj2;
                h7.e eVar2 = kVar.A;
                t8.u.g(kVar.B, (String) serializable, kVar.f69308r, eVar2, (h5.a) obj, true);
                dialog.dismiss();
                break;
            case 3:
                t8.u.c0(s8.m.this.f75738s, ((k1.a) ((ArrayList) serializable).get(0)).f68415c, (Media) obj);
                dialog.hide();
                break;
            case 4:
                m.a.c cVar = ((s8.a0) obj2).f75674d;
                Context context2 = s8.m.this.f75738s;
                String str2 = ((k1.a) ((ArrayList) serializable).get(0)).f68415c;
                h5.a aVar2 = ((c5.b) obj).e().get(0);
                h7.e eVar3 = s8.m.this.f75739t;
                t8.u.W(context2, str2, aVar2);
                dialog.hide();
                break;
            default:
                m.a aVar3 = m.a.this;
                Context context3 = s8.m.this.f75738s;
                h5.a aVar4 = ((c5.b) obj).e().get(0);
                h7.e eVar4 = s8.m.this.f75739t;
                t8.u.W(context3, (String) serializable, aVar4);
                dialog.hide();
                break;
        }
    }

    public /* synthetic */ h(Object obj, Serializable serializable, Object obj2, Dialog dialog, int i2) {
        this.f6726b = i2;
        this.f6728d = obj;
        this.f = serializable;
        this.f6729g = obj2;
        this.f6727c = dialog;
    }
}
