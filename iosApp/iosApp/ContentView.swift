import SwiftUI
import Shared
import ModuleA
import ModuleB

struct ContentView: View {
    @State private var showContent = false

    var body: some View {
        VStack(spacing: 8) {
            //Different modules
            let moduleA = useClassFromA()
            Text("Module A: \(moduleA.hello())")
            let moduleB = useClassFromB()
            Text("Module B: \(moduleB.hello()) ")

            //Typealias
            let myClass = MyClass(property: 5)
            let nestedClass = MyNested(nestedProperty: 6)
            Text("Type alias class is \(nestedClass.nestedProperty)")

            //Top-level function
            Text("The sum is: \(sum(a: myClass, b: nestedClass))")
            
            
            Button("tdfdf") {
                foo()
            }
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .center)
        .padding()
    }

    func testSwiftExport(){
        //Extension function
        let _ = repeated("Hello!", times: 3)
        //Extension property
        let _ = getLen("Hello")
        //Overloading functions
        overloaded(x: "hello")
    }
    
    func foo() {
        let loadedState = (loadedIntState() as? SomeInterface.Loaded)?.data
        
        switch loadedState {
        case let loaded as SomeInterface.Loaded:
            let base = loaded.data
            print("loaded")
        default:
            print("loading")
        }
        let secondEnum = SomeEnum.SECOND_VALUE
        let enumValue = SomeEnumWithAV.SECOND_VALUE.value
        
        print(enumValue)
        
        switch secondEnum {
        case .SECOND_VALUE:
            print("second")
        case .SOME_VALUE:
            print("first")
        default:
            print("unknown")
        }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
