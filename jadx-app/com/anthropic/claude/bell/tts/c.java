package com.anthropic.claude.bell.tts;

import c6.k;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import q41.bf;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final k B(bf bfVar, String str) throws IOException {
        File file = bfVar.toFile();
        file.mkdirs();
        File file2 = new File(file, str);
        if (!file2.createNewFile()) {
            throw new NameTaken();
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            if (file2.delete()) {
                return new k(randomAccessFile, (byte) 4);
            }
            try {
                randomAccessFile.close();
            } catch (Throwable unused) {
            }
            throw new NameNotRemoved();
        } catch (IOException e) {
            file2.delete();
            throw e;
        }
    }
}
