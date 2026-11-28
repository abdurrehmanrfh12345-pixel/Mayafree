package com.getmaya.android.assistant;

import android.service.voice.VoiceInteractionService;
import com.getmaya.android.core.MayaForegroundService;
import defpackage.AT0;
import defpackage.C3160bo0;
import defpackage.W5;
import java.io.File;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/assistant/MayaVoiceInteractionService;", "Landroid/service/voice/VoiceInteractionService;", "<init>", "()V", "p13", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MayaVoiceInteractionService extends VoiceInteractionService {
    public static volatile boolean N;

    @Override // android.service.voice.VoiceInteractionService
    public final void onReady() {
        super.onReady();
        N = true;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        boolean z = MayaForegroundService.A5;
        File file = W5.a;
        AT0.l("ASSISTANT voice interaction service ready (bound) deafStandby=", z);
        if (z) {
            C3160bo0.s(2, this, "when the assistant service was bound", false);
        }
    }

    @Override // android.service.voice.VoiceInteractionService
    public final void onShutdown() {
        N = false;
        W5.c("ASSISTANT voice interaction service shut down (unbound)");
        super.onShutdown();
    }
}
