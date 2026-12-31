package dev.rollczi.litecommands.permission;

import dev.rollczi.litecommands.command.CommandRoute;
import dev.rollczi.litecommands.meta.Meta;
import dev.rollczi.litecommands.meta.MetaHolder;
import dev.rollczi.litecommands.platform.PlatformSender;

public class PermissionServiceImpl implements PermissionService {

    private PermissionResolver permissionResolver = PermissionResolver.createDefault((sender, permission) -> {
        throw new UnsupportedOperationException("Your platform does not support permissions. Please provide a custom PermissionResolver.");
    });

    public PermissionServiceImpl() {
    }

    public PermissionServiceImpl(PermissionResolver permissionResolver) {
        this.permissionResolver = permissionResolver;
    }

    public void setPermissionResolver(PermissionResolver permissionResolver) {
        this.permissionResolver = permissionResolver;
    }

    @Override
    public MissingPermissions validate(PlatformSender sender, MetaHolder metaHolder) {
        return new MissingPermissions(permissionResolver.resolve(sender, metaHolder));
    }

    @Override
    public MissingPermissions validate(PlatformSender sender, Meta meta) {
        return new MissingPermissions(permissionResolver.resolve(sender, MetaHolder.of(meta)));
    }

    @Override
    public boolean isPermitted(PlatformSender sender, MetaHolder metaHolder) {
        if (metaHolder instanceof CommandRoute<?> route) {
            return route.getExecutors().stream().anyMatch(executor -> isPermitted(sender, executor))
                || route.getChildren().stream().anyMatch(child -> isPermitted(sender, child));
        }

        return PermissionService.super.isPermitted(sender, metaHolder);
    }

}
