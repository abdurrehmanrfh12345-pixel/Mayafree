package defpackage;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;

/* renamed from: Uw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2169Uw {
    public static EncoderProfiles a(String str, int i) {
        return CamcorderProfile.getAll(str, i);
    }
}
