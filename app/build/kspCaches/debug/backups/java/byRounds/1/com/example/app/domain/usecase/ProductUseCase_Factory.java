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
public final class ProductUseCase_Factory implements Factory<ProductUseCase> {
  private final Provider<ProductRepository> repositoryProvider;

  public ProductUseCase_Factory(Provider<ProductRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ProductUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ProductUseCase_Factory create(Provider<ProductRepository> repositoryProvider) {
    return new ProductUseCase_Factory(repositoryProvider);
  }

  public static ProductUseCase newInstance(ProductRepository repository) {
    return new ProductUseCase(repository);
  }
}
