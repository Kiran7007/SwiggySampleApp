package com.example.app.feature.productDetails;

import com.example.app.domain.usecase.ProductUseCase;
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
public final class ProductListViewModel_Factory implements Factory<ProductListViewModel> {
  private final Provider<ProductUseCase> getProductUseCaseProvider;

  public ProductListViewModel_Factory(Provider<ProductUseCase> getProductUseCaseProvider) {
    this.getProductUseCaseProvider = getProductUseCaseProvider;
  }

  @Override
  public ProductListViewModel get() {
    return newInstance(getProductUseCaseProvider.get());
  }

  public static ProductListViewModel_Factory create(
      Provider<ProductUseCase> getProductUseCaseProvider) {
    return new ProductListViewModel_Factory(getProductUseCaseProvider);
  }

  public static ProductListViewModel newInstance(ProductUseCase getProductUseCase) {
    return new ProductListViewModel(getProductUseCase);
  }
}
