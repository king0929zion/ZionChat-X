package com.zionchat.app.data

class NoOpWebHostingService : WebHostingService {
    override suspend fun validateConfig(config: WebHostingConfig): Result<Unit> {
        return Result.failure(IllegalStateException("Web hosting module has been removed."))
    }

    override suspend fun deployApp(
        appId: String,
        html: String,
        config: WebHostingConfig
    ): Result<String> {
        return Result.failure(IllegalStateException("Web hosting module has been removed."))
    }
}

class NoOpRuntimePackagingService : RuntimePackagingService {
    override suspend fun triggerRuntimePackaging(
        app: SavedApp,
        deployUrl: String,
        versionModel: Int
    ): Result<SavedApp> {
        return Result.failure(IllegalStateException("Runtime packaging module has been removed."))
    }

    override suspend fun syncRuntimePackaging(app: SavedApp): Result<SavedApp> {
        return Result.failure(IllegalStateException("Runtime packaging module has been removed."))
    }
}
