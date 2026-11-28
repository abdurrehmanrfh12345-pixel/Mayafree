package defpackage;

import android.media.MediaMuxer;
import java.io.FileDescriptor;

/* renamed from: Td, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1989Td {
    public static MediaMuxer a(FileDescriptor fileDescriptor, int i) {
        return new MediaMuxer(fileDescriptor, i);
    }
}
