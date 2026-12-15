package com.movieblast.ui.downloadmanager.core.model;

import a6.a2;
import a6.l0;
import a7.k;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.paging.g;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import b7.l;
import c7.r2;
import com.adjust.sdk.Constants;
import com.applovin.impl.ov;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.movieblast.R;
import com.movieblast.ui.base.BaseActivity;
import com.movieblast.ui.downloadmanager.core.exception.FileAlreadyExistsException;
import com.movieblast.ui.downloadmanager.core.model.data.DownloadResult;
import com.movieblast.ui.downloadmanager.core.model.data.StatusCode;
import com.movieblast.ui.downloadmanager.core.model.data.entity.DownloadInfo;
import com.movieblast.ui.downloadmanager.service.DeleteDownloadsWorker;
import com.movieblast.ui.downloadmanager.service.DownloadService;
import com.movieblast.util.NativeUtils;
import em.h;
import im.j;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Pattern;
import n6.n;
import wl.p;

/* loaded from: classes4.dex */
public class DownloadEngine {
    private static volatile DownloadEngine INSTANCE = null;
    private static final String TAG = "DownloadEngine";
    private final HashMap<UUID, DownloadThread> activeDownloads;
    private final Context appContext;
    private final q6.a connectionReceiver;
    private final yl.b disposables;
    private final HashMap<UUID, ChangeableParams> duringChange;

    /* renamed from: fs, reason: collision with root package name */
    private final n6.e f57670fs;
    private final ConcurrentLinkedQueue<DownloadEngineListener> listeners;
    private final q6.b powerReceiver;
    private final i6.a pref;
    private final DownloadQueue queue;
    private final k6.d repo;

    /* renamed from: com.movieblast.ui.downloadmanager.core.model.DownloadEngine$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$movieblast$ui$downloadmanager$core$model$data$DownloadResult$Status;

        static {
            int[] iArr = new int[DownloadResult.Status.values().length];
            $SwitchMap$com$movieblast$ui$downloadmanager$core$model$data$DownloadResult$Status = iArr;
            try {
                iArr[DownloadResult.Status.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$movieblast$ui$downloadmanager$core$model$data$DownloadResult$Status[DownloadResult.Status.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$movieblast$ui$downloadmanager$core$model$data$DownloadResult$Status[DownloadResult.Status.STOPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface CallListener {
        void apply(DownloadEngineListener downloadEngineListener);
    }

    private DownloadEngine(Context context) {
        yl.b bVar = new yl.b();
        this.disposables = bVar;
        this.activeDownloads = new HashMap<>();
        this.listeners = new ConcurrentLinkedQueue<>();
        this.duringChange = new HashMap<>();
        this.queue = new DownloadQueue();
        this.powerReceiver = new q6.b();
        this.connectionReceiver = new q6.a();
        this.appContext = context;
        this.repo = g6.d.b(context);
        i6.d c2 = g6.d.c(context);
        this.pref = c2;
        this.f57670fs = n.a(context);
        switchConnectionReceiver();
        switchPowerReceiver();
        c2.getClass();
        g gVar = new g(c2, 7);
        int i2 = wl.d.f80524a;
        gm.b bVar2 = new gm.b(gVar);
        mm.c cVar = new mm.c(new bf.a(this, 8), cm.a.e);
        bVar2.c(cVar);
        bVar.c(cVar);
    }

    private void applyParams(final UUID uuid, final ChangeableParams changeableParams, final boolean z2) {
        yl.b bVar = this.disposables;
        jm.g d10 = ((k6.e) this.repo).f68448b.c().n(uuid).d(ln.a.f69653c);
        em.e eVar = new em.e(new am.b() { // from class: com.movieblast.ui.downloadmanager.core.model.f
            @Override // am.b
            public final void accept(Object obj) {
                ChangeableParams changeableParams2 = changeableParams;
                UUID uuid2 = uuid;
                DownloadEngine.this.lambda$applyParams$14(changeableParams2, uuid2, z2, (DownloadInfo) obj);
            }
        }, new k(4, this, uuid));
        d10.b(eVar);
        bVar.c(eVar);
    }

    private String calcHashSum(DownloadInfo downloadInfo, boolean z2) throws IOException {
        BufferedInputStream bufferedInputStream;
        String a10;
        Uri j10 = ((n6.f) this.f57670fs).j(downloadInfo.dirPath, downloadInfo.fileName);
        String str = null;
        if (j10 == null) {
            return null;
        }
        n6.b i2 = ((n6.f) this.f57670fs).i(j10);
        try {
            n6.c cVar = (n6.c) i2;
            FileInputStream fileInputStream = new FileInputStream(cVar.d("r"));
            try {
                if (z2) {
                    bufferedInputStream = new BufferedInputStream(fileInputStream);
                    try {
                        a10 = p6.c.a(Constants.SHA256, bufferedInputStream);
                        bufferedInputStream.close();
                    } finally {
                    }
                } else {
                    bufferedInputStream = new BufferedInputStream(fileInputStream);
                    try {
                        a10 = p6.c.a(SameMD5.TAG, bufferedInputStream);
                        bufferedInputStream.close();
                    } finally {
                    }
                }
                str = a10;
            } catch (IOException unused) {
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
            fileInputStream.close();
            cVar.close();
            return str;
        } catch (Throwable th4) {
            try {
                ((n6.c) i2).close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    private void checkMoveAfterDownload(DownloadInfo downloadInfo) {
        Uri parse;
        i6.d dVar = (i6.d) this.pref;
        if (dVar.f66299b.getBoolean(dVar.f66298a.getString(R.string.pref_key_move_after_download), false) && (parse = Uri.parse(((i6.d) this.pref).c())) != null) {
            ChangeableParams changeableParams = new ChangeableParams();
            changeableParams.dirPath = parse;
            changeParams(downloadInfo.f57686id, changeableParams);
        }
    }

    private boolean checkNoDownloads() {
        return this.activeDownloads.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00cf, code lost:
    
        if (p6.g.c(r10.appContext) <= r2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d1, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e6, code lost:
    
        return r6 | r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e3, code lost:
    
        if (p6.g.c(r10.appContext) <= p6.g.e()) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean checkStopDownloads() {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.movieblast.ui.downloadmanager.core.model.DownloadEngine.checkStopDownloads():boolean");
    }

    private boolean doApplyParams(DownloadInfo downloadInfo, ChangeableParams changeableParams) {
        boolean z2;
        Exception exc;
        String str = changeableParams.url;
        if (str != null) {
            downloadInfo.url = str;
            z2 = true;
        } else {
            z2 = false;
        }
        String str2 = changeableParams.description;
        if (str2 != null) {
            downloadInfo.description = str2;
            z2 = true;
        }
        Boolean bool = changeableParams.unmeteredConnectionsOnly;
        if (bool != null) {
            downloadInfo.unmeteredConnectionsOnly = bool.booleanValue();
            z2 = true;
        }
        Boolean bool2 = changeableParams.retry;
        if (bool2 != null) {
            downloadInfo.retry = bool2.booleanValue();
            z2 = true;
        }
        String str3 = changeableParams.checksum;
        if (str3 != null) {
            downloadInfo.checksum = str3;
            z2 = true;
        }
        String str4 = changeableParams.fileName;
        boolean z3 = str4 != null;
        Uri uri = changeableParams.dirPath;
        boolean z10 = uri != null;
        boolean z11 = changeableParams.url != null;
        boolean z12 = str3 != null;
        if (z3 || z10) {
            try {
                n6.e eVar = this.f57670fs;
                Uri uri2 = downloadInfo.dirPath;
                String str5 = downloadInfo.fileName;
                if (!z10) {
                    uri = uri2;
                }
                if (!z3) {
                    str4 = str5;
                }
                ((n6.f) eVar).k(uri2, str5, uri, str4);
                exc = null;
            } catch (FileAlreadyExistsException | IOException e) {
                exc = new Exception(e);
            }
            if (exc == null) {
                if (z3) {
                    downloadInfo.fileName = changeableParams.fileName;
                }
                if (z10) {
                    downloadInfo.dirPath = changeableParams.dirPath;
                }
            }
            z2 = true;
        }
        if (z12) {
            if (verifyChecksumSync(downloadInfo)) {
                downloadInfo.statusCode = 200;
                downloadInfo.statusMsg = null;
            } else {
                downloadInfo.statusCode = StatusCode.STATUS_CHECKSUM_ERROR;
                downloadInfo.statusMsg = this.appContext.getString(R.string.error_verify_checksum);
            }
        }
        if (z2) {
            ((k6.e) this.repo).c(downloadInfo, true, false);
        }
        return z11;
    }

    private String getBaseUrl(String str) {
        try {
            URL url = new URL(str);
            return url.getProtocol() + "://" + url.getHost() + url.getPath();
        } catch (Exception unused) {
            return str;
        }
    }

    public static DownloadEngine getInstance(@NonNull Context context) {
        if (INSTANCE == null) {
            synchronized (DownloadEngine.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new DownloadEngine(context);
                    }
                } finally {
                }
            }
        }
        return INSTANCE;
    }

    private void handleInfoStatus(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        int i2 = downloadInfo.statusCode;
        if (i2 == 194 || i2 == 195) {
            runDownload(downloadInfo);
        } else {
            if (i2 != 200) {
                return;
            }
            checkMoveAfterDownload(downloadInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSettingsChanged(String str) {
        if (str.equals(this.appContext.getString(R.string.pref_key_umnetered_connections_only)) || str.equals(this.appContext.getString(R.string.pref_key_enable_roaming))) {
            switchConnectionReceiver();
        } else {
            if (!str.equals(this.appContext.getString(R.string.pref_key_download_only_when_charging)) && !str.equals(this.appContext.getString(R.string.pref_key_battery_control))) {
                if (str.equals(this.appContext.getString(R.string.pref_key_custom_battery_control))) {
                    switchPowerReceiver();
                    return;
                }
                return;
            }
            switchPowerReceiver();
        }
        reschedulePendingDownloads();
        rescheduleDownloads();
    }

    private boolean isMaxActiveDownloads() {
        int size = this.activeDownloads.size();
        i6.d dVar = (i6.d) this.pref;
        return size == dVar.f66299b.getInt(dVar.f66298a.getString(R.string.pref_key_max_active_downloads), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$applyParams$13(UUID uuid, String str, Throwable[] thArr, DownloadEngineListener downloadEngineListener) {
        downloadEngineListener.onParamsApplied(uuid, str, thArr[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyParams$14(ChangeableParams changeableParams, final UUID uuid, boolean z2, DownloadInfo downloadInfo) throws Exception {
        final Throwable[] thArr = new Throwable[1];
        try {
        } catch (Throwable th2) {
            try {
                thArr[0] = th2;
                if (!z2) {
                    return;
                }
            } finally {
                this.duringChange.remove(uuid);
                r2 = downloadInfo != null ? downloadInfo.fileName : null;
                notifyListeners(new CallListener() { // from class: com.movieblast.ui.downloadmanager.core.model.a
                    @Override // com.movieblast.ui.downloadmanager.core.model.DownloadEngine.CallListener
                    public final void apply(DownloadEngineListener downloadEngineListener) {
                        DownloadEngine.lambda$applyParams$13(uuid, r2, thArr, downloadEngineListener);
                    }
                });
                if (z2) {
                    runDownload(uuid);
                }
            }
        }
        if (downloadInfo == null) {
            throw new NullPointerException();
        }
        boolean doApplyParams = doApplyParams(downloadInfo, changeableParams);
        this.duringChange.remove(uuid);
        final String str = downloadInfo.fileName;
        notifyListeners(new CallListener() { // from class: com.movieblast.ui.downloadmanager.core.model.a
            @Override // com.movieblast.ui.downloadmanager.core.model.DownloadEngine.CallListener
            public final void apply(DownloadEngineListener downloadEngineListener) {
                DownloadEngine.lambda$applyParams$13(uuid, str, thArr, downloadEngineListener);
            }
        });
        if (!z2 && !doApplyParams) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyParams$16(final UUID uuid, final Throwable th2) throws Exception {
        Log.e(TAG, "Getting info " + uuid + " error: " + Log.getStackTraceString(th2));
        this.duringChange.remove(uuid);
        notifyListeners(new CallListener() { // from class: com.movieblast.ui.downloadmanager.core.model.d
            @Override // com.movieblast.ui.downloadmanager.core.model.DownloadEngine.CallListener
            public final void apply(DownloadEngineListener downloadEngineListener) {
                downloadEngineListener.onParamsApplied(uuid, null, th2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doRunDownload$11(Throwable th2) throws Exception {
        Log.e(TAG, Log.getStackTraceString(th2));
        if (checkNoDownloads()) {
            notifyListeners(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onFinished$17(DownloadInfo downloadInfo) throws Exception {
        return downloadInfo != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinished$18(UUID uuid, DownloadInfo downloadInfo) throws Exception {
        handleInfoStatus(downloadInfo);
        if (checkNoDownloads()) {
            notifyListeners(new e());
        }
        if (TextUtils.isEmpty(downloadInfo.checksum)) {
            return;
        }
        verifyChecksum(uuid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinished$19(UUID uuid, Throwable th2) throws Exception {
        Log.e(TAG, "Getting info " + uuid + " error: " + Log.getStackTraceString(th2));
        if (checkNoDownloads()) {
            notifyListeners(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$pauseResumeDownload$0(DownloadInfo downloadInfo) throws Exception {
        return downloadInfo != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pauseResumeDownload$1(DownloadInfo downloadInfo) {
        ((k6.e) this.repo).c(downloadInfo, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$pauseResumeDownload$2(UUID uuid, DownloadInfo downloadInfo) throws Exception {
        if (!StatusCode.isStatusStoppedOrPaused(downloadInfo.statusCode)) {
            DownloadThread downloadThread = this.activeDownloads.get(uuid);
            if (downloadThread == null || this.duringChange.containsKey(uuid)) {
                return;
            }
            downloadThread.requestPause();
            return;
        }
        if (!downloadInfo.url.contains("?verify=")) {
            runDownload(downloadInfo);
            return;
        }
        String baseUrl = getBaseUrl(downloadInfo.url);
        String a10 = BaseActivity.f57620y ? x5.d.a(baseUrl) : NativeUtils.checkSecureEnvi(baseUrl);
        if (a10 != null) {
            downloadInfo.url = a10;
            ln.a.f69653c.b(new androidx.media3.exoplayer.offline.e(8, this, downloadInfo));
        }
        runDownload(downloadInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$pauseResumeDownload$3(UUID uuid, Throwable th2) throws Exception {
        vt.a.f80298a.c("Getting info " + uuid + " error: " + Log.getStackTraceString(th2), new Object[0]);
        if (checkNoDownloads()) {
            notifyListeners(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$resumeIfError$4(DownloadInfo downloadInfo) throws Exception {
        return downloadInfo != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resumeIfError$5(DownloadInfo downloadInfo) {
        ((k6.e) this.repo).c(downloadInfo, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$resumeIfError$6(DownloadInfo downloadInfo) throws Exception {
        if (StatusCode.isStatusError(downloadInfo.statusCode)) {
            if (!downloadInfo.url.contains("?verify=")) {
                runDownload(downloadInfo);
                return;
            }
            String baseUrl = getBaseUrl(downloadInfo.url);
            String a10 = BaseActivity.f57620y ? x5.d.a(baseUrl) : NativeUtils.checkSecureEnvi(baseUrl);
            if (a10 != null) {
                downloadInfo.url = a10;
                ln.a.f69653c.b(new androidx.media3.exoplayer.audio.f(16, this, downloadInfo));
            }
            runDownload(downloadInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$resumeIfError$7(UUID uuid, Throwable th2) throws Exception {
        vt.a.f80298a.c("Getting info " + uuid + " error: " + Log.getStackTraceString(th2), new Object[0]);
        if (checkNoDownloads()) {
            notifyListeners(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$verifyChecksum$10(UUID uuid, Throwable th2) throws Exception {
        Log.e(TAG, "Getting info " + uuid + " error: " + Log.getStackTraceString(th2));
        if (checkNoDownloads()) {
            notifyListeners(new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$verifyChecksum$8(DownloadInfo downloadInfo) throws Exception {
        return downloadInfo != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$verifyChecksum$9(DownloadInfo downloadInfo) throws Exception {
        if (verifyChecksumSync(downloadInfo)) {
            downloadInfo.statusCode = 200;
            downloadInfo.statusMsg = null;
        } else {
            downloadInfo.statusCode = StatusCode.STATUS_CHECKSUM_ERROR;
            downloadInfo.statusMsg = this.appContext.getString(R.string.error_verify_checksum);
        }
        ((k6.e) this.repo).c(downloadInfo, false, false);
    }

    private void notifyListeners(@NonNull CallListener callListener) {
        Iterator<DownloadEngineListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            DownloadEngineListener next = it.next();
            if (next != null) {
                callListener.apply(next);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void observeDownloadResult(DownloadResult downloadResult) {
        if (downloadResult == null) {
            return;
        }
        this.activeDownloads.remove(downloadResult.infoId);
        scheduleWaitingDownload();
        int i2 = AnonymousClass1.$SwitchMap$com$movieblast$ui$downloadmanager$core$model$data$DownloadResult$Status[downloadResult.status.ordinal()];
        if (i2 == 1) {
            onFinished(downloadResult.infoId);
        } else if (i2 == 2 || i2 == 3) {
            onCancelled(downloadResult.infoId);
        }
    }

    private void onCancelled(UUID uuid) {
        ChangeableParams changeableParams = this.duringChange.get(uuid);
        if (changeableParams != null) {
            applyParams(uuid, changeableParams, true);
        } else if (checkNoDownloads()) {
            notifyListeners(new e());
        }
    }

    private void onFinished(UUID uuid) {
        yl.b bVar = this.disposables;
        hm.d dVar = new hm.d(new jm.f(((k6.e) this.repo).f68448b.c().n(uuid).d(ln.a.f69653c), xl.a.a()), new l0(26));
        hm.b bVar2 = new hm.b(new b(this, uuid, 1), new androidx.media3.exoplayer.trackselection.e(2, this, uuid));
        dVar.a(bVar2);
        bVar.c(bVar2);
    }

    private void runDeleteDownloadsWorker(String[] strArr, boolean z2) {
        WorkManager.getInstance(this.appContext).enqueue(new OneTimeWorkRequest.Builder(DeleteDownloadsWorker.class).setInputData(new Data.Builder().putStringArray("id_list", strArr).putBoolean("with_file", z2).build()).build());
    }

    private void scheduleWaitingDownload() {
        UUID pop;
        if (isMaxActiveDownloads() || (pop = this.queue.pop()) == null) {
            return;
        }
        runDownload(pop);
    }

    private void switchConnectionReceiver() {
        boolean g2 = ((i6.d) this.pref).g();
        boolean b10 = ((i6.d) this.pref).b();
        try {
            this.appContext.unregisterReceiver(this.connectionReceiver);
        } catch (IllegalArgumentException unused) {
        }
        if (g2 || b10) {
            Context context = this.appContext;
            q6.a aVar = this.connectionReceiver;
            int i2 = q6.a.f73616a;
            context.registerReceiver(aVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
    }

    private void switchPowerReceiver() {
        boolean a10 = ((i6.d) this.pref).a();
        i6.d dVar = (i6.d) this.pref;
        boolean z2 = dVar.f66299b.getBoolean(dVar.f66298a.getString(R.string.pref_key_custom_battery_control), false);
        boolean d10 = ((i6.d) this.pref).d();
        try {
            this.appContext.unregisterReceiver(this.powerReceiver);
        } catch (IllegalArgumentException unused) {
        }
        if (z2) {
            Context context = this.appContext;
            q6.b bVar = this.powerReceiver;
            int i2 = q6.b.f73617a;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            context.registerReceiver(bVar, intentFilter);
            rescheduleDownloads();
            return;
        }
        if (a10 || d10) {
            Context context2 = this.appContext;
            q6.b bVar2 = this.powerReceiver;
            int i10 = q6.b.f73617a;
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter2.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
            intentFilter2.addAction("android.intent.action.BATTERY_LOW");
            intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
            context2.registerReceiver(bVar2, intentFilter2);
        }
    }

    private boolean verifyChecksumSync(DownloadInfo downloadInfo) {
        String calcHashSum;
        if (TextUtils.isEmpty(downloadInfo.checksum)) {
            return true;
        }
        try {
            if (Pattern.compile("[A-Fa-f0-9]{32}").matcher(downloadInfo.checksum).matches()) {
                calcHashSum = calcHashSum(downloadInfo, false);
            } else {
                if (!Pattern.compile("[A-Fa-f0-9]{64}").matcher(downloadInfo.checksum).matches()) {
                    throw new IllegalArgumentException("Unknown checksum type:" + downloadInfo.checksum);
                }
                calcHashSum = calcHashSum(downloadInfo, true);
            }
            return calcHashSum != null && calcHashSum.toLowerCase().equals(downloadInfo.checksum.toLowerCase());
        } catch (IOException unused) {
            return false;
        }
    }

    public void addListener(DownloadEngineListener downloadEngineListener) {
        this.listeners.add(downloadEngineListener);
    }

    public void changeParams(@NonNull UUID uuid, @NonNull ChangeableParams changeableParams) {
        Intent intent = new Intent(this.appContext, (Class<?>) DownloadService.class);
        intent.setAction("com.movieblast.ui.downloadmanager.service.ACTION_CHANGE_PARAMS");
        intent.putExtra(DownloadModel.DOWNLOAD_ID, uuid);
        intent.putExtra("params", changeableParams);
        this.appContext.startService(intent);
    }

    public void deleteDownloads(boolean z2, @NonNull UUID... uuidArr) {
        String[] strArr = new String[uuidArr.length];
        for (int i2 = 0; i2 < uuidArr.length; i2++) {
            UUID uuid = uuidArr[i2];
            if (uuid != null) {
                strArr[i2] = uuid.toString();
            }
        }
        runDeleteDownloadsWorker(strArr, z2);
    }

    public synchronized void doChangeParams(@NonNull final UUID uuid, @NonNull ChangeableParams changeableParams) {
        try {
            if (this.duringChange.containsKey(uuid)) {
                return;
            }
            this.duringChange.put(uuid, changeableParams);
            notifyListeners(new CallListener() { // from class: com.movieblast.ui.downloadmanager.core.model.c
                @Override // com.movieblast.ui.downloadmanager.core.model.DownloadEngine.CallListener
                public final void apply(DownloadEngineListener downloadEngineListener) {
                    downloadEngineListener.onApplyingParams(uuid);
                }
            });
            DownloadThread downloadThread = this.activeDownloads.get(uuid);
            if (downloadThread == null || !downloadThread.isRunning()) {
                applyParams(uuid, changeableParams, false);
            } else {
                downloadThread.requestStop();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void doDeleteDownload(@NonNull DownloadInfo downloadInfo, boolean z2) {
        try {
            if (this.duringChange.containsKey(downloadInfo.f57686id)) {
                return;
            }
            DownloadScheduler.undone(this.appContext, downloadInfo);
            ((k6.e) this.repo).a(downloadInfo, z2);
            DownloadThread downloadThread = this.activeDownloads.get(downloadInfo.f57686id);
            if (downloadThread != null) {
                downloadThread.requestStop();
            } else if (checkNoDownloads()) {
                notifyListeners(new e());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void doRunDownload(@NonNull UUID uuid) {
        if (this.duringChange.containsKey(uuid)) {
            return;
        }
        if (isMaxActiveDownloads()) {
            this.queue.push(uuid);
            return;
        }
        DownloadThread downloadThread = this.activeDownloads.get(uuid);
        if (downloadThread == null || !downloadThread.isRunning()) {
            DownloadThreadImpl downloadThreadImpl = new DownloadThreadImpl(uuid, this.repo, this.pref, this.f57670fs, n.b(this.appContext));
            this.activeDownloads.put(uuid, downloadThreadImpl);
            yl.b bVar = this.disposables;
            im.g gVar = new im.g(downloadThreadImpl);
            p pVar = ln.a.f69653c;
            cm.b.d(pVar, "scheduler is null");
            j b10 = new im.k(gVar, pVar).b(xl.a.a());
            h hVar = new h(new a2(this, 5), new a7.b(this, 14));
            b10.c(hVar);
            bVar.c(hVar);
        }
    }

    public boolean hasActiveDownloads() {
        return !this.activeDownloads.isEmpty();
    }

    public synchronized void pauseAllDownloads() {
        DownloadThread value;
        for (Map.Entry<UUID, DownloadThread> entry : this.activeDownloads.entrySet()) {
            if (!this.duringChange.containsKey(entry.getKey()) && (value = entry.getValue()) != null) {
                value.requestPause();
            }
        }
    }

    public void pauseResumeDownload(@NonNull UUID uuid) {
        yl.b bVar = this.disposables;
        hm.d dVar = new hm.d(new jm.f(((k6.e) this.repo).f68448b.c().n(uuid).d(ln.a.f69653c), xl.a.a()), new com.google.android.material.textfield.n(2));
        hm.b bVar2 = new hm.b(new l(3, this, uuid), new b(this, uuid, 0));
        dVar.a(bVar2);
        bVar.c(bVar2);
    }

    public void removeListener(DownloadEngineListener downloadEngineListener) {
        this.listeners.remove(downloadEngineListener);
    }

    public void rescheduleDownloads() {
        if (checkStopDownloads()) {
            stopDownloads();
        } else {
            resumeDownloads(true);
        }
    }

    public void reschedulePendingDownloads() {
        DownloadScheduler.rescheduleAll(this.appContext);
    }

    public void restoreDownloads() {
        DownloadScheduler.restoreDownloads(this.appContext);
    }

    public void resumeDownloads(boolean z2) {
        DownloadScheduler.runAll(this.appContext, z2);
    }

    public void resumeIfError(@NonNull UUID uuid) {
        yl.b bVar = this.disposables;
        hm.d dVar = new hm.d(new jm.f(((k6.e) this.repo).f68448b.c().n(uuid).d(ln.a.f69653c), xl.a.a()), new e());
        hm.b bVar2 = new hm.b(new a7.e(this, 11), new r2(6, this, uuid));
        dVar.a(bVar2);
        bVar.c(bVar2);
    }

    public void runDownload(@NonNull DownloadInfo downloadInfo) {
        DownloadScheduler.run(this.appContext, downloadInfo);
    }

    public synchronized void stopDownloads() {
        DownloadThread value;
        for (Map.Entry<UUID, DownloadThread> entry : this.activeDownloads.entrySet()) {
            if (!this.duringChange.containsKey(entry.getKey()) && (value = entry.getValue()) != null) {
                value.requestStop();
            }
        }
    }

    public void verifyChecksum(@NonNull UUID uuid) {
        yl.b bVar = this.disposables;
        hm.d dVar = new hm.d(((k6.e) this.repo).f68448b.c().n(uuid).d(ln.a.f69653c), new a7.d(25));
        hm.b bVar2 = new hm.b(new a7.f(this, 5), new ov(5, this, uuid));
        dVar.a(bVar2);
        bVar.c(bVar2);
    }

    public void runDownload(@NonNull UUID uuid) {
        DownloadScheduler.run(this.appContext, uuid);
    }

    public void deleteDownloads(boolean z2, @NonNull DownloadInfo... downloadInfoArr) {
        String[] strArr = new String[downloadInfoArr.length];
        for (int i2 = 0; i2 < downloadInfoArr.length; i2++) {
            DownloadInfo downloadInfo = downloadInfoArr[i2];
            if (downloadInfo != null) {
                strArr[i2] = downloadInfo.f57686id.toString();
            }
        }
        runDeleteDownloadsWorker(strArr, z2);
    }
}
