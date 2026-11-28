package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* renamed from: kt, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC5434kt extends InterfaceC6994r72, ReadableByteChannel {
    String C();

    byte[] F();

    int H();

    boolean K();

    String S();

    long Y();

    String a0(long j);

    int d0(C7161rn1 c7161rn1);

    C1945Ss e();

    void i0(long j);

    void m0(C1945Ss c1945Ss, long j);

    C2677Zt o(long j);

    long o0();

    String p0(Charset charset);

    InputStream q0();

    void r(long j);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    boolean v(long j);
}
