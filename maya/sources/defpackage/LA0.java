package defpackage;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public final class LA0 implements Closeable {
    public final boolean N;
    public boolean O;
    public int P;
    public final ReentrantLock Q = new ReentrantLock();
    public final RandomAccessFile R;

    public LA0(boolean z, RandomAccessFile randomAccessFile) {
        this.N = z;
        this.R = randomAccessFile;
    }

    public static C6359oa0 c(LA0 la0) {
        if (!la0.N) {
            throw new IllegalStateException("file handle is read-only".toString());
        }
        ReentrantLock reentrantLock = la0.Q;
        reentrantLock.lock();
        try {
            if (!(!la0.O)) {
                throw new IllegalStateException("closed".toString());
            }
            la0.P++;
            reentrantLock.unlock();
            return new C6359oa0(la0, 0L);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            if (this.O) {
                return;
            }
            this.O = true;
            if (this.P != 0) {
                return;
            }
            synchronized (this) {
                this.R.close();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final C6609pa0 d(long j) {
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            if (!(!this.O)) {
                throw new IllegalStateException("closed".toString());
            }
            this.P++;
            reentrantLock.unlock();
            return new C6609pa0(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() {
        if (!this.N) {
            throw new IllegalStateException("file handle is read-only".toString());
        }
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            if (!(!this.O)) {
                throw new IllegalStateException("closed".toString());
            }
            synchronized (this) {
                this.R.getFD().sync();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.Q;
        reentrantLock.lock();
        try {
            if (!(!this.O)) {
                throw new IllegalStateException("closed".toString());
            }
            synchronized (this) {
                length = this.R.length();
            }
            return length;
        } finally {
            reentrantLock.unlock();
        }
    }
}
