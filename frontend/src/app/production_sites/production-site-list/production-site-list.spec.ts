import { ComponentFixture, TestBed } from '@angular/core/testing';
import { ProductionSiteList } from './production-site-list';

describe('ProductionSiteList', () => {
  let component: ProductionSiteList;
  let fixture: ComponentFixture<ProductionSiteList>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProductionSiteList]
    })
      .compileComponents();

    fixture = TestBed.createComponent(ProductionSiteList);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
