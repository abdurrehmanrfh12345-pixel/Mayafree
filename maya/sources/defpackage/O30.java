package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface O30 extends AutoCloseable {
    long M();

    MediaCodec.BufferInfo Z();

    boolean e0();

    ByteBuffer s();

    long size();
}
