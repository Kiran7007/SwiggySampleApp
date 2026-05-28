package com.example.app.feature.productList;

import androidx.lifecycle.SavedStateHandle;
import com.example.app.domain.usecase.GetProductDetailsUseCase;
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
public final class ProductDetailsViewModel_Factory implements Factory<ProductDetailsViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<GetProductDetailsUseCase> getProductUseCaseProvider;

  public ProductDetailsViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GetProductDetailsUseCase> getProductUseCaseProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.getProductUseCaseProvider = getProductUseCaseProvider;
  }

  @Override
  public ProductDetailsViewModel get() {
    return newInstance(savedStateHandleProvider.get(), getProductUseCaseProvider.get());
  }

  public static ProductDetailsViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<GetProductDetailsUseCase> getProductUseCaseProvider) {
    return new ProductDetailsViewModel_Factory(savedStateHandleProvider, getProductUseCaseProvider);
  }

  public static ProductDetailsViewModel newInstance(SavedStateHandle savedStateHandle,
      GetProductDetailsUseCase getProductUseCase) {
    return new ProductDetailsViewModel(savedStateHandle, getProductUseCase);
  }
}
