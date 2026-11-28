package defpackage;

import android.app.job.JobParameters;
import androidx.work.impl.background.systemjob.SystemJobService;

/* renamed from: Te2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1996Te2 {
    public static int a(JobParameters jobParameters) {
        int stopReason = jobParameters.getStopReason();
        int i = SystemJobService.R;
        switch (stopReason) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case TYPE_UINT32_VALUE:
            case TYPE_ENUM_VALUE:
            case 15:
                return stopReason;
            default:
                return -512;
        }
    }
}
