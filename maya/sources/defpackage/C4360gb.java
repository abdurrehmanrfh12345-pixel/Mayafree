package defpackage;

import android.graphics.Matrix;
import android.media.Image;

/* renamed from: gb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4360gb implements InterfaceC7188ru0 {
    public final Image N;
    public final CP[] O;
    public final C5652ll P;

    public C4360gb(Image image) {
        this.N = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.O = new CP[planes.length];
            for (int i = 0; i < planes.length; i++) {
                this.O[i] = new CP(planes[i], 6);
            }
        } else {
            this.O = new CP[0];
        }
        this.P = new C5652ll(C8380wf2.b, image.getTimestamp(), 0, new Matrix());
    }

    @Override // defpackage.InterfaceC7188ru0
    public final Image N() {
        return this.N;
    }

    @Override // defpackage.InterfaceC7188ru0
    public final int a() {
        return this.N.getHeight();
    }

    @Override // defpackage.InterfaceC7188ru0
    public final int b() {
        return this.N.getWidth();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.N.close();
    }

    @Override // defpackage.InterfaceC7188ru0
    public final int h() {
        return this.N.getFormat();
    }

    @Override // defpackage.InterfaceC7188ru0
    public final CP[] k() {
        return this.O;
    }

    @Override // defpackage.InterfaceC7188ru0
    public final InterfaceC3434cu0 p() {
        return this.P;
    }
}
