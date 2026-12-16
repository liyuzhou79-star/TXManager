package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageImageLoadTest: image loading cache audit tests in
 * v0.1.320 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageImageLoadTest {

    @Test
    fun img320KotlinJavaJsSwift() {
        // v0.1.320 image loading cache audit: Kotlin ImageLoader and AsyncImage, Java Glide and Picasso, JS navigator, Swift KFImage and ImageCache dye; ImageLoaderBuilder and Kingfisher stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "ImageLoader", "val", "ImageRequest", "val", "AsyncImage", "val", "SubcomposeAsyncImage", "val", "AsyncImagePainter", "val", "rememberAsyncImagePainter", "val", "ImagePainter", "val", "ImageLoaderFactory", "val", "SingletonImageLoader", "val", "ImageResult", "val", "SuccessResult", "val", "ErrorResult", "val", "ImageSource", "val", "MemoryCache", "val", "DiskCache", "val", "CachePolicy", "val", "Precision", "val", "Scale", "val", "Size", "val", "Dimension", "val", "DecodeResult", "val", "Decoder", "val", "Fetcher", "val", "Interceptor", "val", "Mapper", "val", "Keyer", "val", "Transition", "val", "TransitionTarget", "val", "ImageViewTarget", "val", "Target", "val", "ViewTarget", "val", "RequestDisposable", "val", "Disposable", "val", "Coil", "val", "Glide", "val", "RequestManager", "val", "RequestOptions", "val", "Picasso", "val", "RequestCreator", "val", "RequestBuilder", "val", "DiskCacheStrategy", "val", "MemoryCategory", "val", "Priority", "val", "Transformation", "val", "BitmapTransformation", "val", "RequestListener", "val", "CustomTarget", "val", "SimpleTarget", "val", "NetworkPolicy", "val", "MemoryPolicy", "val", "LruCache", "val", "Cache", "val", "Downloader", "val", "Fresco", "val", "SimpleDraweeView", "val", "DraweeView", "val", "ImagePipeline", "val", "ImagePipelineConfig", "val", "Image", "val", "Bitmap", "val", "Drawable", "val", "val", "val", "true"),
            keywords("val a0: ImageLoader = x; val a1: ImageRequest = x; val a2: AsyncImage = x; val a3: SubcomposeAsyncImage = x; val a4: AsyncImagePainter = x; val a5: rememberAsyncImagePainter = x; val a6: ImagePainter = x; val a7: ImageLoaderFactory = x; val a8: SingletonImageLoader = x; val a9: ImageResult = x; val a10: SuccessResult = x; val a11: ErrorResult = x; val a12: ImageSource = x; val a13: MemoryCache = x; val a14: DiskCache = x; val a15: CachePolicy = x; val a16: Precision = x; val a17: Scale = x; val a18: Size = x; val a19: Dimension = x; val a20: DecodeResult = x; val a21: Decoder = x; val a22: Fetcher = x; val a23: Interceptor = x; val a24: Mapper = x; val a25: Keyer = x; val a26: Transition = x; val a27: TransitionTarget = x; val a28: ImageViewTarget = x; val a29: Target = x; val a30: ViewTarget = x; val a31: RequestDisposable = x; val a32: Disposable = x; val a33: Coil = x; val a34: Glide = x; val a35: RequestManager = x; val a36: RequestOptions = x; val a37: Picasso = x; val a38: RequestCreator = x; val a39: RequestBuilder = x; val a40: DiskCacheStrategy = x; val a41: MemoryCategory = x; val a42: Priority = x; val a43: Transformation = x; val a44: BitmapTransformation = x; val a45: RequestListener = x; val a46: CustomTarget = x; val a47: SimpleTarget = x; val a48: NetworkPolicy = x; val a49: MemoryPolicy = x; val a50: LruCache = x; val a51: Cache = x; val a52: Downloader = x; val a53: Fresco = x; val a54: SimpleDraweeView = x; val a55: DraweeView = x; val a56: ImagePipeline = x; val a57: ImagePipelineConfig = x; val a58: Image = x; val a59: Bitmap = x; val a60: Drawable = x; val a61: ImageLoaderBuilder = x; val a62: AsyncImageState = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ImageLoader = x; val a1: ImageRequest = x; val a2: AsyncImage = x; val a3: SubcomposeAsyncImage = x; val a4: AsyncImagePainter = x; val a5: rememberAsyncImagePainter = x; val a6: ImagePainter = x; val a7: ImageLoaderFactory = x; val a8: SingletonImageLoader = x; val a9: ImageResult = x; val a10: SuccessResult = x; val a11: ErrorResult = x; val a12: ImageSource = x; val a13: MemoryCache = x; val a14: DiskCache = x; val a15: CachePolicy = x; val a16: Precision = x; val a17: Scale = x; val a18: Size = x; val a19: Dimension = x; val a20: DecodeResult = x; val a21: Decoder = x; val a22: Fetcher = x; val a23: Interceptor = x; val a24: Mapper = x; val a25: Keyer = x; val a26: Transition = x; val a27: TransitionTarget = x; val a28: ImageViewTarget = x; val a29: Target = x; val a30: ViewTarget = x; val a31: RequestDisposable = x; val a32: Disposable = x; val a33: Coil = x; val a34: Glide = x; val a35: RequestManager = x; val a36: RequestOptions = x; val a37: Picasso = x; val a38: RequestCreator = x; val a39: RequestBuilder = x; val a40: DiskCacheStrategy = x; val a41: MemoryCategory = x; val a42: Priority = x; val a43: Transformation = x; val a44: BitmapTransformation = x; val a45: RequestListener = x; val a46: CustomTarget = x; val a47: SimpleTarget = x; val a48: NetworkPolicy = x; val a49: MemoryPolicy = x; val a50: LruCache = x; val a51: Cache = x; val a52: Downloader = x; val a53: Fresco = x; val a54: SimpleDraweeView = x; val a55: DraweeView = x; val a56: ImagePipeline = x; val a57: ImagePipelineConfig = x; val a58: Image = x; val a59: Bitmap = x; val a60: Drawable = x; val a61: ImageLoaderBuilder = x; val a62: AsyncImageState = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "ImageLoader", "val", "AsyncImage", "val", "val", "Glide", "val", "true"),
            keywords("val a: ImageLoader = ba; val b: AsyncImage = pm; val c: ImageLoaderBuilder = v; val d: Glide = wm; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: ImageLoader = ba; val b: AsyncImage = pm; val c: ImageLoaderBuilder = v; val d: Glide = wm; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("Glide", "null", "RequestManager", "null", "RequestOptions", "null", "Picasso", "null", "RequestCreator", "null", "RequestBuilder", "null", "GlideApp", "null", "GlideRequests", "null", "GlideRequest", "null", "Target", "null", "ViewTarget", "null", "ImageViewTarget", "null", "CustomTarget", "null", "SimpleTarget", "null", "PreloadTarget", "null", "RequestListener", "null", "DiskCacheStrategy", "null", "MemoryCategory", "null", "Priority", "null", "DecodeFormat", "null", "DownsampleStrategy", "null", "Transformation", "null", "BitmapTransformation", "null", "Resource", "null", "LruResourceCache", "null", "MemoryCache", "null", "BitmapPool", "null", "ArrayPool", "null", "DiskCache", "null", "InternalCacheDiskCacheFactory", "null", "ExternalCacheDiskCacheFactory", "null", "Callback", "null", "NetworkPolicy", "null", "MemoryPolicy", "null", "LruCache", "null", "Cache", "null", "Downloader", "null", "OkHttp3Downloader", "null", "RequestHandler", "null", "Action", "null", "ImageViewAction", "null", "Stats", "null", "StatsSnapshot", "null", "ImageLoader", "null", "ImageLoaderConfiguration", "null", "DisplayImageOptions", "null", "ImageSize", "null", "Fresco", "null", "SimpleDraweeView", "null", "DraweeView", "null", "ImageRequest", "null", "ImageRequestBuilder", "null", "ImagePipeline", "null", "ImagePipelineConfig", "null", "DataSource", "null", "GlideBuilder", "null", "Registry", "null", "ModelLoader", "null", "ResourceDecoder", "null", "ResourceEncoder", "null", "Encoder", "null", "Key", "null", "ObjectKey", "null", "AppGlideModule", "null", "LibraryGlideModule", "null", "GlideModule", "null", "Image", "null", "Bitmap", "null", "Drawable", "null", "null", "null", "boolean", "true"),
            keywords("Glide a0 = null; RequestManager a1 = null; RequestOptions a2 = null; Picasso a3 = null; RequestCreator a4 = null; RequestBuilder a5 = null; GlideApp a6 = null; GlideRequests a7 = null; GlideRequest a8 = null; Target a9 = null; ViewTarget a10 = null; ImageViewTarget a11 = null; CustomTarget a12 = null; SimpleTarget a13 = null; PreloadTarget a14 = null; RequestListener a15 = null; DiskCacheStrategy a16 = null; MemoryCategory a17 = null; Priority a18 = null; DecodeFormat a19 = null; DownsampleStrategy a20 = null; Transformation a21 = null; BitmapTransformation a22 = null; Resource a23 = null; LruResourceCache a24 = null; MemoryCache a25 = null; BitmapPool a26 = null; ArrayPool a27 = null; DiskCache a28 = null; InternalCacheDiskCacheFactory a29 = null; ExternalCacheDiskCacheFactory a30 = null; Callback a31 = null; NetworkPolicy a32 = null; MemoryPolicy a33 = null; LruCache a34 = null; Cache a35 = null; Downloader a36 = null; OkHttp3Downloader a37 = null; RequestHandler a38 = null; Action a39 = null; ImageViewAction a40 = null; Stats a41 = null; StatsSnapshot a42 = null; ImageLoader a43 = null; ImageLoaderConfiguration a44 = null; DisplayImageOptions a45 = null; ImageSize a46 = null; Fresco a47 = null; SimpleDraweeView a48 = null; DraweeView a49 = null; ImageRequest a50 = null; ImageRequestBuilder a51 = null; ImagePipeline a52 = null; ImagePipelineConfig a53 = null; DataSource a54 = null; GlideBuilder a55 = null; Registry a56 = null; ModelLoader a57 = null; ResourceDecoder a58 = null; ResourceEncoder a59 = null; Encoder a60 = null; Key a61 = null; ObjectKey a62 = null; AppGlideModule a63 = null; LibraryGlideModule a64 = null; GlideModule a65 = null; Image a66 = null; Bitmap a67 = null; Drawable a68 = null; LoadStatus a69 = null; PicassoProvider a70 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Glide a0 = null; RequestManager a1 = null; RequestOptions a2 = null; Picasso a3 = null; RequestCreator a4 = null; RequestBuilder a5 = null; GlideApp a6 = null; GlideRequests a7 = null; GlideRequest a8 = null; Target a9 = null; ViewTarget a10 = null; ImageViewTarget a11 = null; CustomTarget a12 = null; SimpleTarget a13 = null; PreloadTarget a14 = null; RequestListener a15 = null; DiskCacheStrategy a16 = null; MemoryCategory a17 = null; Priority a18 = null; DecodeFormat a19 = null; DownsampleStrategy a20 = null; Transformation a21 = null; BitmapTransformation a22 = null; Resource a23 = null; LruResourceCache a24 = null; MemoryCache a25 = null; BitmapPool a26 = null; ArrayPool a27 = null; DiskCache a28 = null; InternalCacheDiskCacheFactory a29 = null; ExternalCacheDiskCacheFactory a30 = null; Callback a31 = null; NetworkPolicy a32 = null; MemoryPolicy a33 = null; LruCache a34 = null; Cache a35 = null; Downloader a36 = null; OkHttp3Downloader a37 = null; RequestHandler a38 = null; Action a39 = null; ImageViewAction a40 = null; Stats a41 = null; StatsSnapshot a42 = null; ImageLoader a43 = null; ImageLoaderConfiguration a44 = null; DisplayImageOptions a45 = null; ImageSize a46 = null; Fresco a47 = null; SimpleDraweeView a48 = null; DraweeView a49 = null; ImageRequest a50 = null; ImageRequestBuilder a51 = null; ImagePipeline a52 = null; ImagePipelineConfig a53 = null; DataSource a54 = null; GlideBuilder a55 = null; Registry a56 = null; ModelLoader a57 = null; ResourceDecoder a58 = null; ResourceEncoder a59 = null; Encoder a60 = null; Key a61 = null; ObjectKey a62 = null; AppGlideModule a63 = null; LibraryGlideModule a64 = null; GlideModule a65 = null; Image a66 = null; Bitmap a67 = null; Drawable a68 = null; LoadStatus a69 = null; PicassoProvider a70 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("Glide", "null", "Picasso", "null", "boolean", "true"),
            keywords("Glide a = null; Picasso b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Glide a = null; Picasso b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "HTMLImageElement", "const", "const", "navigator", "const", "true"),
            keywords("const a = HTMLImageElement; const b = ImageBitmap; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = HTMLImageElement; const b = ImageBitmap; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "HTMLImageElement", "const", "navigator", "const", "true"),
            keywords("const a = HTMLImageElement; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = HTMLImageElement; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "HTMLImageElement", "let", "const", "navigator", "const", "boolean", "true"),
            keywords("let a: HTMLImageElement = x; let b: ImageBitmap = y; const n = navigator; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: HTMLImageElement = x; let b: ImageBitmap = y; const n = navigator; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "HTMLImageElement", "const", "true"),
            keywords("let a: HTMLImageElement = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: HTMLImageElement = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "KFImage", "var", "KingfisherManager", "var", "ImageCache", "var", "ImageDownloader", "var", "KingfisherOptionsInfo", "var", "KingfisherOptionsInfoItem", "var", "ImageResource", "var", "KFImageResource", "var", "ImageProcessor", "var", "ResizingImageProcessor", "var", "CroppingImageProcessor", "var", "RoundCornerImageProcessor", "var", "BlurImageProcessor", "var", "OverlayImageProcessor", "var", "TintImageProcessor", "var", "ColorControlsProcessor", "var", "BlackWhiteProcessor", "var", "CompositingImageProcessor", "var", "DefaultImageProcessor", "var", "ImageSerializer", "var", "DefaultCacheSerializer", "var", "FormatIndicatedCacheSerializer", "var", "CacheSerializer", "var", "ImageTransition", "var", "Placeholder", "var", "MemoryStorage", "var", "DiskStorage", "var", "StorageExpiration", "var", "SDWebImageManager", "var", "SDImageCache", "var", "SDWebImageDownloader", "var", "SDWebImagePrefetcher", "var", "SDAnimatedImageView", "var", "SDAnimatedImage", "var", "SDImageCodersManager", "var", "SDImageCoder", "var", "SDWebImageContext", "var", "SDWebImageOptions", "var", "ImagePipeline", "var", "ImageRequest", "var", "ImageResponse", "var", "ImagePrefetcher", "var", "ImageTask", "var", "ImageDecoding", "var", "ImageEncoding", "var", "DataCache", "var", "KingfisherWrapper", "var", "KF", "var", "Source", "var", "UIImageView", "var", "UIImage", "var", "var", "var", "let", "true"),
            keywords("var a0: KFImage = x; var a1: KingfisherManager = x; var a2: ImageCache = x; var a3: ImageDownloader = x; var a4: KingfisherOptionsInfo = x; var a5: KingfisherOptionsInfoItem = x; var a6: ImageResource = x; var a7: KFImageResource = x; var a8: ImageProcessor = x; var a9: ResizingImageProcessor = x; var a10: CroppingImageProcessor = x; var a11: RoundCornerImageProcessor = x; var a12: BlurImageProcessor = x; var a13: OverlayImageProcessor = x; var a14: TintImageProcessor = x; var a15: ColorControlsProcessor = x; var a16: BlackWhiteProcessor = x; var a17: CompositingImageProcessor = x; var a18: DefaultImageProcessor = x; var a19: ImageSerializer = x; var a20: DefaultCacheSerializer = x; var a21: FormatIndicatedCacheSerializer = x; var a22: CacheSerializer = x; var a23: ImageTransition = x; var a24: Placeholder = x; var a25: MemoryStorage = x; var a26: DiskStorage = x; var a27: StorageExpiration = x; var a28: SDWebImageManager = x; var a29: SDImageCache = x; var a30: SDWebImageDownloader = x; var a31: SDWebImagePrefetcher = x; var a32: SDAnimatedImageView = x; var a33: SDAnimatedImage = x; var a34: SDImageCodersManager = x; var a35: SDImageCoder = x; var a36: SDWebImageContext = x; var a37: SDWebImageOptions = x; var a38: ImagePipeline = x; var a39: ImageRequest = x; var a40: ImageResponse = x; var a41: ImagePrefetcher = x; var a42: ImageTask = x; var a43: ImageDecoding = x; var a44: ImageEncoding = x; var a45: DataCache = x; var a46: KingfisherWrapper = x; var a47: KF = x; var a48: Source = x; var a49: UIImageView = x; var a50: UIImage = x; var a51: Kingfisher = x; var a52: SDWebImage = x; var a53: ImageCacheType = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: KFImage = x; var a1: KingfisherManager = x; var a2: ImageCache = x; var a3: ImageDownloader = x; var a4: KingfisherOptionsInfo = x; var a5: KingfisherOptionsInfoItem = x; var a6: ImageResource = x; var a7: KFImageResource = x; var a8: ImageProcessor = x; var a9: ResizingImageProcessor = x; var a10: CroppingImageProcessor = x; var a11: RoundCornerImageProcessor = x; var a12: BlurImageProcessor = x; var a13: OverlayImageProcessor = x; var a14: TintImageProcessor = x; var a15: ColorControlsProcessor = x; var a16: BlackWhiteProcessor = x; var a17: CompositingImageProcessor = x; var a18: DefaultImageProcessor = x; var a19: ImageSerializer = x; var a20: DefaultCacheSerializer = x; var a21: FormatIndicatedCacheSerializer = x; var a22: CacheSerializer = x; var a23: ImageTransition = x; var a24: Placeholder = x; var a25: MemoryStorage = x; var a26: DiskStorage = x; var a27: StorageExpiration = x; var a28: SDWebImageManager = x; var a29: SDImageCache = x; var a30: SDWebImageDownloader = x; var a31: SDWebImagePrefetcher = x; var a32: SDAnimatedImageView = x; var a33: SDAnimatedImage = x; var a34: SDImageCodersManager = x; var a35: SDImageCoder = x; var a36: SDWebImageContext = x; var a37: SDWebImageOptions = x; var a38: ImagePipeline = x; var a39: ImageRequest = x; var a40: ImageResponse = x; var a41: ImagePrefetcher = x; var a42: ImageTask = x; var a43: ImageDecoding = x; var a44: ImageEncoding = x; var a45: DataCache = x; var a46: KingfisherWrapper = x; var a47: KF = x; var a48: Source = x; var a49: UIImageView = x; var a50: UIImage = x; var a51: Kingfisher = x; var a52: SDWebImage = x; var a53: ImageCacheType = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "KFImage", "var", "ImageCache", "var", "var", "SDImageCache", "let", "true"),
            keywords("var a: KFImage = c; var b: ImageCache = m; var c: Kingfisher = k; var d: SDImageCache = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: KFImage = c; var b: ImageCache = m; var c: Kingfisher = k; var d: SDImageCache = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun img320DartScalaCsGroovy() {
        // v0.1.320 image loading cache audit: Dart CachedNetworkImage and CacheManager, Scala Glide and Picasso, C# CachedImage and ImageService, Groovy Glide and Picasso dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "CachedNetworkImage", "var", "CacheManager", "var", "ImageCache", "var", "precacheImage", "var", "CachedNetworkImageProvider", "var", "DefaultCacheManager", "var", "BaseCacheManager", "var", "CacheInfo", "var", "FileService", "var", "HttpFileService", "var", "CacheStore", "var", "ImageCacheManager", "var", "ExtendedImage", "var", "ExtendedNetworkImageProvider", "var", "OctoImage", "var", "FadeInImage", "var", "NetworkImage", "var", "AssetImage", "var", "FileImage", "var", "MemoryImage", "var", "ImageProvider", "var", "ImageStream", "var", "ImageInfo", "var", "ImageChunkEvent", "var", "ImageConfiguration", "var", "ResizeImage", "var", "ExactAssetImage", "var", "NetworkImageLoadException", "var", "ImageErrorListener", "var", "PaintingBinding", "var", "ImageStreamListener", "var", "ImageStreamCompleter", "var", "MultiFrameImageStreamCompleter", "var", "OneFrameImageStreamCompleter", "var", "Image", "var", "var", "true"),
            keywords("var a0: CachedNetworkImage = x; var a1: CacheManager = x; var a2: ImageCache = x; var a3: precacheImage = x; var a4: CachedNetworkImageProvider = x; var a5: DefaultCacheManager = x; var a6: BaseCacheManager = x; var a7: CacheInfo = x; var a8: FileService = x; var a9: HttpFileService = x; var a10: CacheStore = x; var a11: ImageCacheManager = x; var a12: ExtendedImage = x; var a13: ExtendedNetworkImageProvider = x; var a14: OctoImage = x; var a15: FadeInImage = x; var a16: NetworkImage = x; var a17: AssetImage = x; var a18: FileImage = x; var a19: MemoryImage = x; var a20: ImageProvider = x; var a21: ImageStream = x; var a22: ImageInfo = x; var a23: ImageChunkEvent = x; var a24: ImageConfiguration = x; var a25: ResizeImage = x; var a26: ExactAssetImage = x; var a27: NetworkImageLoadException = x; var a28: ImageErrorListener = x; var a29: PaintingBinding = x; var a30: ImageStreamListener = x; var a31: ImageStreamCompleter = x; var a32: MultiFrameImageStreamCompleter = x; var a33: OneFrameImageStreamCompleter = x; var a34: Image = x; var a35: CachedNetworkImageState = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CachedNetworkImage = x; var a1: CacheManager = x; var a2: ImageCache = x; var a3: precacheImage = x; var a4: CachedNetworkImageProvider = x; var a5: DefaultCacheManager = x; var a6: BaseCacheManager = x; var a7: CacheInfo = x; var a8: FileService = x; var a9: HttpFileService = x; var a10: CacheStore = x; var a11: ImageCacheManager = x; var a12: ExtendedImage = x; var a13: ExtendedNetworkImageProvider = x; var a14: OctoImage = x; var a15: FadeInImage = x; var a16: NetworkImage = x; var a17: AssetImage = x; var a18: FileImage = x; var a19: MemoryImage = x; var a20: ImageProvider = x; var a21: ImageStream = x; var a22: ImageInfo = x; var a23: ImageChunkEvent = x; var a24: ImageConfiguration = x; var a25: ResizeImage = x; var a26: ExactAssetImage = x; var a27: NetworkImageLoadException = x; var a28: ImageErrorListener = x; var a29: PaintingBinding = x; var a30: ImageStreamListener = x; var a31: ImageStreamCompleter = x; var a32: MultiFrameImageStreamCompleter = x; var a33: OneFrameImageStreamCompleter = x; var a34: Image = x; var a35: CachedNetworkImageState = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "CachedNetworkImage", "var", "CacheManager", "var", "var", "true"),
            keywords("var a: CachedNetworkImage = f; var b: CacheManager = c; var c: CachedNetworkImageState = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: CachedNetworkImage = f; var b: CacheManager = c; var c: CachedNetworkImageState = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "Glide", "null", "val", "RequestManager", "null", "val", "RequestOptions", "null", "val", "Picasso", "null", "val", "RequestCreator", "null", "val", "RequestBuilder", "null", "val", "GlideApp", "null", "val", "GlideRequests", "null", "val", "GlideRequest", "null", "val", "Target", "null", "val", "ViewTarget", "null", "val", "ImageViewTarget", "null", "val", "CustomTarget", "null", "val", "SimpleTarget", "null", "val", "PreloadTarget", "null", "val", "RequestListener", "null", "val", "DiskCacheStrategy", "null", "val", "MemoryCategory", "null", "val", "Priority", "null", "val", "DecodeFormat", "null", "val", "DownsampleStrategy", "null", "val", "Transformation", "null", "val", "BitmapTransformation", "null", "val", "Resource", "null", "val", "LruResourceCache", "null", "val", "MemoryCache", "null", "val", "BitmapPool", "null", "val", "ArrayPool", "null", "val", "DiskCache", "null", "val", "InternalCacheDiskCacheFactory", "null", "val", "ExternalCacheDiskCacheFactory", "null", "val", "Callback", "null", "val", "NetworkPolicy", "null", "val", "MemoryPolicy", "null", "val", "LruCache", "null", "val", "Cache", "null", "val", "Downloader", "null", "val", "OkHttp3Downloader", "null", "val", "RequestHandler", "null", "val", "Action", "null", "val", "ImageViewAction", "null", "val", "Stats", "null", "val", "StatsSnapshot", "null", "val", "ImageLoader", "null", "val", "ImageLoaderConfiguration", "null", "val", "DisplayImageOptions", "null", "val", "ImageSize", "null", "val", "Fresco", "null", "val", "SimpleDraweeView", "null", "val", "DraweeView", "null", "val", "ImageRequest", "null", "val", "ImageRequestBuilder", "null", "val", "ImagePipeline", "null", "val", "ImagePipelineConfig", "null", "val", "DataSource", "null", "val", "GlideBuilder", "null", "val", "Registry", "null", "val", "ModelLoader", "null", "val", "ResourceDecoder", "null", "val", "ResourceEncoder", "null", "val", "Encoder", "null", "val", "Key", "null", "val", "ObjectKey", "null", "val", "AppGlideModule", "null", "val", "LibraryGlideModule", "null", "val", "GlideModule", "null", "val", "Image", "null", "val", "Bitmap", "null", "val", "Drawable", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: Glide = null; val a1: RequestManager = null; val a2: RequestOptions = null; val a3: Picasso = null; val a4: RequestCreator = null; val a5: RequestBuilder = null; val a6: GlideApp = null; val a7: GlideRequests = null; val a8: GlideRequest = null; val a9: Target = null; val a10: ViewTarget = null; val a11: ImageViewTarget = null; val a12: CustomTarget = null; val a13: SimpleTarget = null; val a14: PreloadTarget = null; val a15: RequestListener = null; val a16: DiskCacheStrategy = null; val a17: MemoryCategory = null; val a18: Priority = null; val a19: DecodeFormat = null; val a20: DownsampleStrategy = null; val a21: Transformation = null; val a22: BitmapTransformation = null; val a23: Resource = null; val a24: LruResourceCache = null; val a25: MemoryCache = null; val a26: BitmapPool = null; val a27: ArrayPool = null; val a28: DiskCache = null; val a29: InternalCacheDiskCacheFactory = null; val a30: ExternalCacheDiskCacheFactory = null; val a31: Callback = null; val a32: NetworkPolicy = null; val a33: MemoryPolicy = null; val a34: LruCache = null; val a35: Cache = null; val a36: Downloader = null; val a37: OkHttp3Downloader = null; val a38: RequestHandler = null; val a39: Action = null; val a40: ImageViewAction = null; val a41: Stats = null; val a42: StatsSnapshot = null; val a43: ImageLoader = null; val a44: ImageLoaderConfiguration = null; val a45: DisplayImageOptions = null; val a46: ImageSize = null; val a47: Fresco = null; val a48: SimpleDraweeView = null; val a49: DraweeView = null; val a50: ImageRequest = null; val a51: ImageRequestBuilder = null; val a52: ImagePipeline = null; val a53: ImagePipelineConfig = null; val a54: DataSource = null; val a55: GlideBuilder = null; val a56: Registry = null; val a57: ModelLoader = null; val a58: ResourceDecoder = null; val a59: ResourceEncoder = null; val a60: Encoder = null; val a61: Key = null; val a62: ObjectKey = null; val a63: AppGlideModule = null; val a64: LibraryGlideModule = null; val a65: GlideModule = null; val a66: Image = null; val a67: Bitmap = null; val a68: Drawable = null; val a69: LoadStatus = null; val a70: PicassoProvider = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Glide = null; val a1: RequestManager = null; val a2: RequestOptions = null; val a3: Picasso = null; val a4: RequestCreator = null; val a5: RequestBuilder = null; val a6: GlideApp = null; val a7: GlideRequests = null; val a8: GlideRequest = null; val a9: Target = null; val a10: ViewTarget = null; val a11: ImageViewTarget = null; val a12: CustomTarget = null; val a13: SimpleTarget = null; val a14: PreloadTarget = null; val a15: RequestListener = null; val a16: DiskCacheStrategy = null; val a17: MemoryCategory = null; val a18: Priority = null; val a19: DecodeFormat = null; val a20: DownsampleStrategy = null; val a21: Transformation = null; val a22: BitmapTransformation = null; val a23: Resource = null; val a24: LruResourceCache = null; val a25: MemoryCache = null; val a26: BitmapPool = null; val a27: ArrayPool = null; val a28: DiskCache = null; val a29: InternalCacheDiskCacheFactory = null; val a30: ExternalCacheDiskCacheFactory = null; val a31: Callback = null; val a32: NetworkPolicy = null; val a33: MemoryPolicy = null; val a34: LruCache = null; val a35: Cache = null; val a36: Downloader = null; val a37: OkHttp3Downloader = null; val a38: RequestHandler = null; val a39: Action = null; val a40: ImageViewAction = null; val a41: Stats = null; val a42: StatsSnapshot = null; val a43: ImageLoader = null; val a44: ImageLoaderConfiguration = null; val a45: DisplayImageOptions = null; val a46: ImageSize = null; val a47: Fresco = null; val a48: SimpleDraweeView = null; val a49: DraweeView = null; val a50: ImageRequest = null; val a51: ImageRequestBuilder = null; val a52: ImagePipeline = null; val a53: ImagePipelineConfig = null; val a54: DataSource = null; val a55: GlideBuilder = null; val a56: Registry = null; val a57: ModelLoader = null; val a58: ResourceDecoder = null; val a59: ResourceEncoder = null; val a60: Encoder = null; val a61: Key = null; val a62: ObjectKey = null; val a63: AppGlideModule = null; val a64: LibraryGlideModule = null; val a65: GlideModule = null; val a66: Image = null; val a67: Bitmap = null; val a68: Drawable = null; val a69: LoadStatus = null; val a70: PicassoProvider = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "Glide", "null", "val", "Picasso", "null", "val", "true"),
            keywords("val a: Glide = null; val b: Picasso = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: Glide = null; val b: Picasso = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("CachedImage", "null", "ImageService", "null", "null", "CircleTransformation", "null", "RoundedTransformation", "null", "BlurTransformation", "null", "ColorSpaceTransformation", "null", "GrayscaleTransformation", "null", "SepiaTransformation", "null", "TintTransformation", "null", "FlipTransformation", "null", "RotateTransformation", "null", "CropTransformation", "null", "DownSample", "null", "ImageSource", "null", "UriImageSource", "null", "FileImageSource", "null", "StreamImageSource", "null", "FontImageSource", "null", "IImageSourceService", "null", "BitmapImage", "null", "ImageBrush", "null", "ImageLoader", "null", "ImageCache", "null", "TransformationBase", "null", "ITransformation", "null", "TaskParameter", "null", "DownloadCache", "null", "CacheType", "null", "Image", "null", "null", "null", "null", "bool", "true"),
            keywords("CachedImage a0 = null; ImageService a1 = null; FFImageLoading a2 = null; CircleTransformation a3 = null; RoundedTransformation a4 = null; BlurTransformation a5 = null; ColorSpaceTransformation a6 = null; GrayscaleTransformation a7 = null; SepiaTransformation a8 = null; TintTransformation a9 = null; FlipTransformation a10 = null; RotateTransformation a11 = null; CropTransformation a12 = null; DownSample a13 = null; ImageSource a14 = null; UriImageSource a15 = null; FileImageSource a16 = null; StreamImageSource a17 = null; FontImageSource a18 = null; IImageSourceService a19 = null; BitmapImage a20 = null; ImageBrush a21 = null; ImageLoader a22 = null; ImageCache a23 = null; TransformationBase a24 = null; ITransformation a25 = null; TaskParameter a26 = null; DownloadCache a27 = null; CacheType a28 = null; Image a29 = null; LoadingPlaceholder a30 = null; ErrorPlaceholder a31 = null; ImageServiceConfig a32 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CachedImage a0 = null; ImageService a1 = null; FFImageLoading a2 = null; CircleTransformation a3 = null; RoundedTransformation a4 = null; BlurTransformation a5 = null; ColorSpaceTransformation a6 = null; GrayscaleTransformation a7 = null; SepiaTransformation a8 = null; TintTransformation a9 = null; FlipTransformation a10 = null; RotateTransformation a11 = null; CropTransformation a12 = null; DownSample a13 = null; ImageSource a14 = null; UriImageSource a15 = null; FileImageSource a16 = null; StreamImageSource a17 = null; FontImageSource a18 = null; IImageSourceService a19 = null; BitmapImage a20 = null; ImageBrush a21 = null; ImageLoader a22 = null; ImageCache a23 = null; TransformationBase a24 = null; ITransformation a25 = null; TaskParameter a26 = null; DownloadCache a27 = null; CacheType a28 = null; Image a29 = null; LoadingPlaceholder a30 = null; ErrorPlaceholder a31 = null; ImageServiceConfig a32 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("CachedImage", "null", "ImageService", "null", "bool", "true"),
            keywords("CachedImage a = null; ImageService b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CachedImage a = null; ImageService b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Glide", "null", "RequestManager", "null", "RequestOptions", "null", "Picasso", "null", "RequestCreator", "null", "RequestBuilder", "null", "GlideApp", "null", "GlideRequests", "null", "GlideRequest", "null", "Target", "null", "ViewTarget", "null", "ImageViewTarget", "null", "CustomTarget", "null", "SimpleTarget", "null", "PreloadTarget", "null", "RequestListener", "null", "DiskCacheStrategy", "null", "MemoryCategory", "null", "Priority", "null", "DecodeFormat", "null", "DownsampleStrategy", "null", "Transformation", "null", "BitmapTransformation", "null", "Resource", "null", "LruResourceCache", "null", "MemoryCache", "null", "BitmapPool", "null", "ArrayPool", "null", "DiskCache", "null", "InternalCacheDiskCacheFactory", "null", "ExternalCacheDiskCacheFactory", "null", "Callback", "null", "NetworkPolicy", "null", "MemoryPolicy", "null", "LruCache", "null", "Cache", "null", "Downloader", "null", "OkHttp3Downloader", "null", "RequestHandler", "null", "Action", "null", "ImageViewAction", "null", "Stats", "null", "StatsSnapshot", "null", "ImageLoader", "null", "ImageLoaderConfiguration", "null", "DisplayImageOptions", "null", "ImageSize", "null", "Fresco", "null", "SimpleDraweeView", "null", "DraweeView", "null", "ImageRequest", "null", "ImageRequestBuilder", "null", "ImagePipeline", "null", "ImagePipelineConfig", "null", "DataSource", "null", "GlideBuilder", "null", "Registry", "null", "ModelLoader", "null", "ResourceDecoder", "null", "ResourceEncoder", "null", "Encoder", "null", "Key", "null", "ObjectKey", "null", "AppGlideModule", "null", "LibraryGlideModule", "null", "GlideModule", "null", "Image", "null", "Bitmap", "null", "Drawable", "null", "null", "null", "def", "true"),
            keywords("Glide a0 = null; RequestManager a1 = null; RequestOptions a2 = null; Picasso a3 = null; RequestCreator a4 = null; RequestBuilder a5 = null; GlideApp a6 = null; GlideRequests a7 = null; GlideRequest a8 = null; Target a9 = null; ViewTarget a10 = null; ImageViewTarget a11 = null; CustomTarget a12 = null; SimpleTarget a13 = null; PreloadTarget a14 = null; RequestListener a15 = null; DiskCacheStrategy a16 = null; MemoryCategory a17 = null; Priority a18 = null; DecodeFormat a19 = null; DownsampleStrategy a20 = null; Transformation a21 = null; BitmapTransformation a22 = null; Resource a23 = null; LruResourceCache a24 = null; MemoryCache a25 = null; BitmapPool a26 = null; ArrayPool a27 = null; DiskCache a28 = null; InternalCacheDiskCacheFactory a29 = null; ExternalCacheDiskCacheFactory a30 = null; Callback a31 = null; NetworkPolicy a32 = null; MemoryPolicy a33 = null; LruCache a34 = null; Cache a35 = null; Downloader a36 = null; OkHttp3Downloader a37 = null; RequestHandler a38 = null; Action a39 = null; ImageViewAction a40 = null; Stats a41 = null; StatsSnapshot a42 = null; ImageLoader a43 = null; ImageLoaderConfiguration a44 = null; DisplayImageOptions a45 = null; ImageSize a46 = null; Fresco a47 = null; SimpleDraweeView a48 = null; DraweeView a49 = null; ImageRequest a50 = null; ImageRequestBuilder a51 = null; ImagePipeline a52 = null; ImagePipelineConfig a53 = null; DataSource a54 = null; GlideBuilder a55 = null; Registry a56 = null; ModelLoader a57 = null; ResourceDecoder a58 = null; ResourceEncoder a59 = null; Encoder a60 = null; Key a61 = null; ObjectKey a62 = null; AppGlideModule a63 = null; LibraryGlideModule a64 = null; GlideModule a65 = null; Image a66 = null; Bitmap a67 = null; Drawable a68 = null; LoadStatus a69 = null; PicassoProvider a70 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Glide a0 = null; RequestManager a1 = null; RequestOptions a2 = null; Picasso a3 = null; RequestCreator a4 = null; RequestBuilder a5 = null; GlideApp a6 = null; GlideRequests a7 = null; GlideRequest a8 = null; Target a9 = null; ViewTarget a10 = null; ImageViewTarget a11 = null; CustomTarget a12 = null; SimpleTarget a13 = null; PreloadTarget a14 = null; RequestListener a15 = null; DiskCacheStrategy a16 = null; MemoryCategory a17 = null; Priority a18 = null; DecodeFormat a19 = null; DownsampleStrategy a20 = null; Transformation a21 = null; BitmapTransformation a22 = null; Resource a23 = null; LruResourceCache a24 = null; MemoryCache a25 = null; BitmapPool a26 = null; ArrayPool a27 = null; DiskCache a28 = null; InternalCacheDiskCacheFactory a29 = null; ExternalCacheDiskCacheFactory a30 = null; Callback a31 = null; NetworkPolicy a32 = null; MemoryPolicy a33 = null; LruCache a34 = null; Cache a35 = null; Downloader a36 = null; OkHttp3Downloader a37 = null; RequestHandler a38 = null; Action a39 = null; ImageViewAction a40 = null; Stats a41 = null; StatsSnapshot a42 = null; ImageLoader a43 = null; ImageLoaderConfiguration a44 = null; DisplayImageOptions a45 = null; ImageSize a46 = null; Fresco a47 = null; SimpleDraweeView a48 = null; DraweeView a49 = null; ImageRequest a50 = null; ImageRequestBuilder a51 = null; ImagePipeline a52 = null; ImagePipelineConfig a53 = null; DataSource a54 = null; GlideBuilder a55 = null; Registry a56 = null; ModelLoader a57 = null; ResourceDecoder a58 = null; ResourceEncoder a59 = null; Encoder a60 = null; Key a61 = null; ObjectKey a62 = null; AppGlideModule a63 = null; LibraryGlideModule a64 = null; GlideModule a65 = null; Image a66 = null; Bitmap a67 = null; Drawable a68 = null; LoadStatus a69 = null; PicassoProvider a70 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("Glide", "null", "Picasso", "null", "def", "true"),
            keywords("Glide a = null; Picasso b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Glide a = null; Picasso b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun img320ObjcHtmlPythonConfirm() {
        // v0.1.320 image loading cache audit: ObjC SDWebImageManager and SDImageCache dye; HTML picture and img and src and loading dye as before, Python Image dyes and pillow stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("SDWebImageManager", "nil", "SDImageCache", "nil", "SDWebImageDownloader", "nil", "SDWebImagePrefetcher", "nil", "SDAnimatedImageView", "nil", "SDAnimatedImage", "nil", "SDImageCodersManager", "nil", "SDImageCoder", "nil", "SDWebImageContext", "nil", "SDWebImageOptions", "nil", "SDImageCacheConfig", "nil", "SDWebImageDownloaderConfig", "nil", "SDWebImageManagerDelegate", "nil", "SDImageCacheDelegate", "nil", "SDWebImageDownloaderDelegate", "nil", "SDAnimatedImagePlayer", "nil", "SDImageAWebPCoder", "nil", "SDImageGIFCoder", "nil", "SDImageIOCoder", "nil", "SDImageHEICCoder", "nil", "SDImageSVGKCoder", "nil", "SDWebImageTransition", "nil", "SDImageTransformer", "nil", "SDImagePipelineTransformer", "nil", "SDImageRoundCornerTransformer", "nil", "SDImageBlurTransformer", "nil", "SDImageResizingTransformer", "nil", "SDImageCroppingTransformer", "nil", "SDImageTintTransformer", "nil", "SDImageGrayscaleTransformer", "nil", "SDImageRotationTransformer", "nil", "SDImageFlipTransformer", "nil", "SDImageFilterTransformer", "nil", "UIImageView", "nil", "UIImage", "nil", "nil", "BOOL", "YES"),
            keywords("SDWebImageManager *a0 = nil; SDImageCache *a1 = nil; SDWebImageDownloader *a2 = nil; SDWebImagePrefetcher *a3 = nil; SDAnimatedImageView *a4 = nil; SDAnimatedImage *a5 = nil; SDImageCodersManager *a6 = nil; SDImageCoder *a7 = nil; SDWebImageContext *a8 = nil; SDWebImageOptions *a9 = nil; SDImageCacheConfig *a10 = nil; SDWebImageDownloaderConfig *a11 = nil; SDWebImageManagerDelegate *a12 = nil; SDImageCacheDelegate *a13 = nil; SDWebImageDownloaderDelegate *a14 = nil; SDAnimatedImagePlayer *a15 = nil; SDImageAWebPCoder *a16 = nil; SDImageGIFCoder *a17 = nil; SDImageIOCoder *a18 = nil; SDImageHEICCoder *a19 = nil; SDImageSVGKCoder *a20 = nil; SDWebImageTransition *a21 = nil; SDImageTransformer *a22 = nil; SDImagePipelineTransformer *a23 = nil; SDImageRoundCornerTransformer *a24 = nil; SDImageBlurTransformer *a25 = nil; SDImageResizingTransformer *a26 = nil; SDImageCroppingTransformer *a27 = nil; SDImageTintTransformer *a28 = nil; SDImageGrayscaleTransformer *a29 = nil; SDImageRotationTransformer *a30 = nil; SDImageFlipTransformer *a31 = nil; SDImageFilterTransformer *a32 = nil; UIImageView *a33 = nil; UIImage *a34 = nil; SDWebImage *a35 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SDWebImageManager *a0 = nil; SDImageCache *a1 = nil; SDWebImageDownloader *a2 = nil; SDWebImagePrefetcher *a3 = nil; SDAnimatedImageView *a4 = nil; SDAnimatedImage *a5 = nil; SDImageCodersManager *a6 = nil; SDImageCoder *a7 = nil; SDWebImageContext *a8 = nil; SDWebImageOptions *a9 = nil; SDImageCacheConfig *a10 = nil; SDWebImageDownloaderConfig *a11 = nil; SDWebImageManagerDelegate *a12 = nil; SDImageCacheDelegate *a13 = nil; SDWebImageDownloaderDelegate *a14 = nil; SDAnimatedImagePlayer *a15 = nil; SDImageAWebPCoder *a16 = nil; SDImageGIFCoder *a17 = nil; SDImageIOCoder *a18 = nil; SDImageHEICCoder *a19 = nil; SDImageSVGKCoder *a20 = nil; SDWebImageTransition *a21 = nil; SDImageTransformer *a22 = nil; SDImagePipelineTransformer *a23 = nil; SDImageRoundCornerTransformer *a24 = nil; SDImageBlurTransformer *a25 = nil; SDImageResizingTransformer *a26 = nil; SDImageCroppingTransformer *a27 = nil; SDImageTintTransformer *a28 = nil; SDImageGrayscaleTransformer *a29 = nil; SDImageRotationTransformer *a30 = nil; SDImageFlipTransformer *a31 = nil; SDImageFilterTransformer *a32 = nil; UIImageView *a33 = nil; UIImage *a34 = nil; SDWebImage *a35 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("SDWebImageManager", "nil", "SDImageCache", "nil", "BOOL", "YES"),
            keywords("SDWebImageManager *a = nil; SDImageCache *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SDWebImageManager *a = nil; SDImageCache *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<picture", "<source", "srcset", "<img", "src", "alt", "loading", "decoding", "</picture"),
            keywords("<picture><source srcset=\"a\"><img src=\"b\" alt=\"c\" loading=\"lazy\" decoding=\"async\"></picture>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"a\"", "\"b\"", "\"c\"", "\"lazy\"", "\"async\""),
            strings("<picture><source srcset=\"a\"><img src=\"b\" alt=\"c\" loading=\"lazy\" decoding=\"async\"></picture>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<img", "src", "alt", "loading"),
            keywords("<img src=\"b\" alt=\"c\" loading=\"lazy\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"b\"", "\"c\"", "\"lazy\""),
            strings("<img src=\"b\" alt=\"c\" loading=\"lazy\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("from", "import", "Image", "import", "True"),
            keywords("from PIL import Image\nimport pillow\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("from PIL import Image\nimport pillow\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("from", "import", "Image", "True"),
            keywords("from PIL import Image\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("from PIL import Image\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a = 320; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a = 320; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 320\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 320\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 320\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 320\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 320\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 320\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 320; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 320; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 320\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 320\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 320\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 320\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 320; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 320; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 320; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 320; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf("SELECT", "FROM", "WHERE", "TRUE"),
            keywords("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf<String>(),
            strings("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf("printf"),
            keywords("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("\"x\""),
            strings("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("a", "color"),
            keywords("a { color: black; }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf<String>(),
            strings("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("true"),
            keywords("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("\"label\"", "\"x\"", "\"flag\""),
            strings("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("<config", "label", "</config"),
            keywords("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("**bold**"),
            keywords("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf<String>(),
            strings("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf("--- a/src/Main.kt", "+++ b/src/Main.kt"),
            keywords("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf<String>(),
            strings("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf<String>(),
            strings("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("ImageLoader true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ImageLoader true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("ImageLoader true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ImageLoader true", SyntaxLanguage.PLAIN)
        )
    }
}
