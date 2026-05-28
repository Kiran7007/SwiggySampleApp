package com.example.app.domain.usecase;

import com.example.app.domain.repository.ProductRepository;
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
public final class GetProductDetailsUseCase_Factory implements Factory<GetProductDetailsUseCase> {
  private final Provider<ProductRepository> repositoryProvider;

  public GetProductDetailsUseCase_Factory(Provider<ProductRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetProductDetailsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetProductDetailsUseCase_Factory create(
      Provider<ProductRepository> repositoryProvider) {
    return new GetProductDetailsUseCase_Factory(repositoryProvider);
  }

  public static GetProductDetailsUseCase newInstance(ProductRepository repository) {
    return new GetProductDetailsUseCase(repository);
  }
}
