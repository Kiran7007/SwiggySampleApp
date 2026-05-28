package com.example.app.di;

import com.example.app.data.ProductAPIInterface;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class AppModule_ProvideRetrofitFactory implements Factory<ProductAPIInterface> {
  @Override
  public ProductAPIInterface get() {
    return provideRetrofit();
  }

  public static AppModule_ProvideRetrofitFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ProductAPIInterface provideRetrofit() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideRetrofit());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideRetrofitFactory INSTANCE = new AppModule_ProvideRetrofitFactory();
  }
}
