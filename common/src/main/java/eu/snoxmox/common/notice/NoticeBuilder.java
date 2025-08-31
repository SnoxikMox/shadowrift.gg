package eu.snoxmox.common.notice;

import eu.snoxmox.common.notice.notices.*;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class NoticeBuilder {

    private final String message;
    private final NoticeType type;

    public Notice build() {
        return switch (type) {
            case CHAT -> new ChatNotice(message);
            case ACTION_BAR -> new ActionBarNotice(message);
            case TITLE -> new TitleNotice(message);
            case SUBTITLE -> new SubTitleNotice(message);
            case SOUND -> new SoundNotice(message);
            default -> throw new IllegalArgumentException("Unsupported notice type: " + type);
        };
    }


}
