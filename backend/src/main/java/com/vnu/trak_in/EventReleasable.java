package com.vnu.trak_in;

import com.vnu.trak_in.user.AbstractEvent;

import java.util.List;

public interface EventReleasable {
    List<AbstractEvent> releaseEvents();
}
