package com.example.app.data.repository;

import com.example.app.data.ProductAPIInterface;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class ProductRepositoryImpl_Factory implements Factory<ProductRepositoryImpl> {
  private final Provider<ProductAPIInterface> remoteProvider;

  public ProductRepositoryImpl_Factory(Provider<ProductAPIInterface> remoteProvider) {
    this.remoteProvider = remoteProvider;
  }

  @Override
  public ProductRepositoryImpl get() {
    return newInstance(remoteProvider.get());
  }

  public static ProductRepositoryImpl_Factory create(Provider<ProductAPIInterface> remoteProvider) {
    return new ProductRepositoryImpl_Factory(remoteProvider);
  }

  public static ProductRepositoryImpl newInstance(ProductAPIInterface remote) {
    return new ProductRepositoryImpl(remote);
  }
}
