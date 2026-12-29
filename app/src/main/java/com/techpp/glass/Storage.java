package com.techpp.glass;

import android.content.Context;

import java.io.File;
import java.io.IOException;

/**
 * Talkies' own folder, Android/data/com.techpp.glass/files. Android can say it has none: right after the TV starts, or
 * with its storage unmounted. A File made from that null is a relative path, which never becomes the real one.
 */
final class Storage {
    private Storage() { }

    /** files/{@code name}, or null while there's no storage. */
    static File file(Context c, String name) {
        File base = c.getExternalFilesDir(null);
        return base == null ? null : new File(base, name);
    }

    /** The same, for code that already deals with a file it can't read or write. */
    static File need(Context c, String name) throws IOException {
        File f = file(c, name);
        if (f == null) throw new IOException("Storage isn't ready");
        return f;
    }
}
