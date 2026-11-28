package com.getmaya.android.telemetry;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import defpackage.AbstractC7349sY;
import defpackage.AbstractC7583tU;
import defpackage.C3160bo0;
import defpackage.C5744m71;
import defpackage.C5912mn1;
import defpackage.C6162nn1;
import defpackage.CS;
import defpackage.EnumC7579tT;
import defpackage.KX2;
import defpackage.LV;
import defpackage.LX2;
import java.util.regex.Pattern;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/getmaya/android/telemetry/OpsUploader;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "bo0", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class OpsUploader extends CoroutineWorker {
    public static final C3160bo0 U = new C3160bo0(7);
    public static volatile String V = "";
    public static final C5744m71 W;

    static {
        Pattern pattern = C5744m71.d;
        W = AbstractC7583tU.c("application/json");
    }

    public OpsUploader(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CS cs) {
        C5912mn1 c5912mn1;
        int i;
        if (cs instanceof C5912mn1) {
            c5912mn1 = (C5912mn1) cs;
            int i2 = c5912mn1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5912mn1.S = i2 - Integer.MIN_VALUE;
                Object obj = c5912mn1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5912mn1.S;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C6162nn1 c6162nn1 = new C6162nn1(this, null);
                    c5912mn1.S = 1;
                    obj = KX2.h(lv, c6162nn1, c5912mn1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            }
        }
        c5912mn1 = new C5912mn1(this, cs);
        Object obj2 = c5912mn1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5912mn1.S;
        if (i != 0) {
        }
        return obj2;
    }
}
